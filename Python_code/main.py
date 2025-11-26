from datetime import datetime
def get_today_date():
    today = datetime.now()
    return today.strftime("%Y/%m/%d")

def main():
    print("Hello, I'm BOTAN!")
    today = get_today_date()
    print("今日の日付: ", today)

if __name__ == "__main__":
    main()