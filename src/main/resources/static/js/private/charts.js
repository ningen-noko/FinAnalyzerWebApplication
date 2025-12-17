// JavaScript для интерактивных диаграмм FinAnalyzer

document.addEventListener('DOMContentLoaded', function() {
    // Элементы диаграммы
    const incomePieChart = document.getElementById('incomePieChart');
    const legendItems = document.querySelectorAll('.legend-item');
    const chartPieBtn = document.getElementById('chartPieBtn');
    const chartBarBtn = document.getElementById('chartBarBtn');
    const chartRefreshBtn = document.getElementById('chartRefreshBtn');
    const chartExportBtn = document.getElementById('chartExportBtn');
    const comparisonBars = document.getElementById('comparisonBars');

    // Данные для диаграммы
    const chartData = [
        { id: 1, label: 'Зарплата', value: 85000, percentage: 55, color: '#2E8B57' },
        { id: 2, label: 'Фриланс', value: 25000, percentage: 20, color: '#4CAF50' },
        { id: 3, label: 'Инвестиции', value: 3500, percentage: 15, color: '#2196F3' },
        { id: 4, label: 'Аренда', value: 40000, percentage: 10, color: '#FFC107' }
    ];

    // Функция для обновления данных диаграммы
    function updateChartData() {
        // В реальном приложении здесь был бы запрос к серверу
        console.log('Обновление данных диаграммы...');

        // Анимация обновления
        if (incomePieChart) {
            incomePieChart.classList.add('chart-updating');
            setTimeout(() => {
                incomePieChart.classList.remove('chart-updating');
            }, 500);
        }

        showMessage('Данные диаграммы обновлены', 'success');
    }

    // Функция для экспорта диаграммы
    function exportChart() {
        showMessage('Экспорт диаграммы в формате PNG...', 'info');

        // В реальном приложении здесь была бы логика экспорта
        setTimeout(() => {
            showMessage('Диаграмма успешно экспортирована', 'success');
        }, 1500);
    }

    // Функция для переключения между типами диаграмм
    function switchToPieChart() {
        if (incomePieChart) incomePieChart.style.display = 'block';
        if (comparisonBars) comparisonBars.style.display = 'none';

        // Обновляем активные кнопки
        if (chartPieBtn) chartPieBtn.classList.add('active');
        if (chartBarBtn) chartBarBtn.classList.remove('active');
    }

    function switchToBarChart() {
        if (incomePieChart) incomePieChart.style.display = 'none';
        if (comparisonBars) comparisonBars.style.display = 'block';

        // Обновляем активные кнопки
        if (chartPieBtn) chartPieBtn.classList.remove('active');
        if (chartBarBtn) chartBarBtn.classList.add('active');
    }

    // Взаимодействие с элементами легенды
    if (legendItems.length > 0) {
        legendItems.forEach(item => {
            item.addEventListener('mouseenter', function() {
                const segmentId = this.getAttribute('data-segment');
                highlightSegment(segmentId);
            });

            item.addEventListener('mouseleave', function() {
                removeHighlight();
            });

            item.addEventListener('click', function() {
                const segmentId = this.getAttribute('data-segment');
                const segmentData = chartData.find(d => d.id == segmentId);

                if (segmentData) {
                    showSegmentDetails(segmentData);
                }
            });
        });
    }

    // Функция для выделения сегмента диаграммы
    function highlightSegment(segmentId) {
        // Убираем выделение у всех элементов
        legendItems.forEach(item => {
            item.classList.remove('highlighted');
        });

        // Добавляем выделение текущему элементу
        const currentItem = document.querySelector(`.legend-item[data-segment="${segmentId}"]`);
        if (currentItem) {
            currentItem.classList.add('highlighted');
        }

        // В реальном приложении здесь можно добавить анимацию выделения сегмента
    }

    // Функция для снятия выделения
    function removeHighlight() {
        legendItems.forEach(item => {
            item.classList.remove('highlighted');
        });
    }

    // Функция для показа деталей сегмента
    function showSegmentDetails(segmentData) {
        const modalHtml = `
            <div class="modal-overlay" id="segmentDetailsModal">
                <div class="modal">
                    <div class="modal-header">
                        <h3>${segmentData.label}</h3>
                        <button class="modal-close" id="closeSegmentModal">&times;</button>
                    </div>
                    
                    <div class="modal-body">
                        <div style="display: flex; align-items: center; margin-bottom: 20px;">
                            <div style="width: 30px; height: 30px; background-color: ${segmentData.color}; border-radius: 4px; margin-right: 15px;"></div>
                            <div>
                                <h4 style="margin-bottom: 5px;">${segmentData.label}</h4>
                                <p style="color: var(--text-light); font-size: 0.9rem;">${segmentData.percentage}% от общего дохода</p>
                            </div>
                        </div>
                        
                        <div style="background-color: #f9f9f9; border-radius: 8px; padding: 20px; margin-bottom: 20px;">
                            <div style="display: flex; justify-content: space-between; margin-bottom: 10px;">
                                <span>Сумма:</span>
                                <span style="font-weight: 600; color: var(--primary-color);">₽${segmentData.value.toLocaleString('ru-RU')}</span>
                            </div>
                            <div style="display: flex; justify-content: space-between; margin-bottom: 10px;">
                                <span>Доля:</span>
                                <span style="font-weight: 600;">${segmentData.percentage}%</span>
                            </div>
                            <div style="display: flex; justify-content: space-between;">
                                <span>Среднее в месяц:</span>
                                <span style="font-weight: 600;">₽${Math.round(segmentData.value / 12).toLocaleString('ru-RU')}</span>
                            </div>
                        </div>
                        
                        <div>
                            <h4 style="margin-bottom: 10px;">Транзакции в этой категории</h4>
                            <ul style="list-style: none; padding: 0;">
                                <li style="padding: 10px 0; border-bottom: 1px solid #eee; display: flex; justify-content: space-between;">
                                    <span>Октябрь 2023</span>
                                    <span style="font-weight: 600; color: var(--primary-color);">₽${segmentData.value.toLocaleString('ru-RU')}</span>
                                </li>
                                <li style="padding: 10px 0; border-bottom: 1px solid #eee; display: flex; justify-content: space-between;">
                                    <span>Сентябрь 2023</span>
                                    <span style="font-weight: 600; color: var(--primary-color);">₽${Math.round(segmentData.value * 0.95).toLocaleString('ru-RU')}</span>
                                </li>
                                <li style="padding: 10px 0; display: flex; justify-content: space-between;">
                                    <span>Август 2023</span>
                                    <span style="font-weight: 600; color: var(--primary-color);">₽${Math.round(segmentData.value * 0.9).toLocaleString('ru-RU')}</span>
                                </li>
                            </ul>
                        </div>
                    </div>
                    
                    <div class="modal-footer">
                        <button type="button" class="modal-btn modal-btn-secondary" id="closeSegmentModalBtn">Закрыть</button>
                    </div>
                </div>
            </div>
        `;

        // Добавляем модальное окно в DOM
        document.body.insertAdjacentHTML('beforeend', modalHtml);

        // Показываем модальное окно
        const modal = document.getElementById('segmentDetailsModal');
        modal.classList.add('active');
        document.body.style.overflow = 'hidden';

        // Обработчики закрытия модального окна
        const closeButtons = [
            document.getElementById('closeSegmentModal'),
            document.getElementById('closeSegmentModalBtn')
        ];

        closeButtons.forEach(button => {
            if (button) {
                button.addEventListener('click', function() {
                    modal.classList.remove('active');
                    document.body.style.overflow = '';

                    // Удаляем модальное окно из DOM через небольшой таймаут
                    setTimeout(() => {
                        modal.remove();
                    }, 300);
                });
            }
        });

        // Закрытие при клике вне модального окна
        modal.addEventListener('click', function(e) {
            if (e.target === modal) {
                modal.classList.remove('active');
                document.body.style.overflow = '';

                setTimeout(() => {
                    modal.remove();
                }, 300);
            }
        });
    }

    // Обработчики событий для кнопок управления
    if (chartPieBtn) {
        chartPieBtn.addEventListener('click', switchToPieChart);
    }

    if (chartBarBtn) {
        chartBarBtn.addEventListener('click', switchToBarChart);
    }

    if (chartRefreshBtn) {
        chartRefreshBtn.addEventListener('click', updateChartData);
    }

    if (chartExportBtn) {
        chartExportBtn.addEventListener('click', exportChart);
    }

    // Функция для показа сообщений
    function showMessage(text, type) {
        // Удаляем предыдущее сообщение, если есть
        const existingMessage = document.querySelector('.alert-message');
        if (existingMessage) {
            existingMessage.remove();
        }

        // Создаем элемент сообщения
        const messageEl = document.createElement('div');
        messageEl.className = `alert-message alert-${type}`;
        messageEl.innerHTML = `
            <div class="alert-content">
                <span class="alert-text">${text}</span>
                <button class="alert-close">&times;</button>
            </div>
        `;

        // Добавляем в тело документа
        document.body.appendChild(messageEl);

        // Анимация появления
        setTimeout(() => {
            messageEl.classList.add('show');
        }, 10);

        // Закрытие по кнопке
        const closeBtn = messageEl.querySelector('.alert-close');
        closeBtn.addEventListener('click', function() {
            messageEl.classList.remove('show');
            setTimeout(() => {
                messageEl.remove();
            }, 300);
        });

        // Автозакрытие через 5 секунд
        setTimeout(() => {
            if (messageEl.parentNode) {
                messageEl.classList.remove('show');
                setTimeout(() => {
                    if (messageEl.parentNode) {
                        messageEl.remove();
                    }
                }, 300);
            }
        }, 5000);
    }

    // Инициализация диаграммы
    function initChart() {
        console.log('Диаграмма доходов инициализирована');

        // В реальном приложении здесь можно загрузить данные с сервера
        // и динамически построить диаграмму

        // Пример динамического обновления данных
        setTimeout(() => {
            // Анимация загрузки данных
            const pieCenter = document.querySelector('.pie-center-value');
            if (pieCenter) {
                pieCenter.textContent = '₽153,500';
            }
        }, 1000);
    }

    // Инициализируем диаграмму при загрузке страницы
    initChart();
});