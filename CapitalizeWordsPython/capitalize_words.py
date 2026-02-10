def capitalize_words(sentence):
    if not sentence:
        return sentence

    result = []
    start_of_word = True

    for char in sentence:
        if char.isalpha():
            if start_of_word:
                result.append(char.upper())
                start_of_word = False
            else:
                result.append(char.lower())
        else:
            result.append(char)
            start_of_word = True

    return "".join(result)


    sentence = "this is a tree."

    output = capitalize_words(sentence)

    print("Original:", sentence)
    print("Capitalized:", output)
