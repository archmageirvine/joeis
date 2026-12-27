package irvine.oeis.a206;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.transform.DecimalDivisorFunctions;
import java.util.PriorityQueue;

/**
 * A206159 Numbers needing at most two digits to write all positive divisors in decimal representation.
 * @author Gregory Morse
 */
public class A206159 extends Sequence1 {

  private static final class Word implements Comparable<Word> {
    private final Z mValue;
    private final int mExtra;

    private Word(final Z value, final int extra) {
      mValue = value;
      mExtra = extra;
    }

    @Override
    public int compareTo(final Word other) {
      return mValue.compareTo(other.mValue);
    }
  }

  private final PriorityQueue<Word> mWords = new PriorityQueue<>();
  {
    for (int d = 1; d <= 9; ++d) {
      mWords.add(new Word(Z.valueOf(d), d == 1 ? -1 : d));
    }
  }

  @Override
  public Z next() {
    while (true) {
      final Word word = mWords.remove();
      final Z value = word.mValue.multiply(10);
      mWords.add(new Word(value.add(1), word.mExtra));
      if (word.mExtra >= 0) {
        mWords.add(new Word(value.add(word.mExtra), word.mExtra));
      } else {
        for (int d = 0; d <= 9; ++d) {
          if (d != 1) {
            mWords.add(new Word(value.add(d), d));
          }
        }
      }
      if (DecimalDivisorFunctions.usesOnlyTwoDigits(word.mValue, word.mExtra)) {
        return word.mValue;
      }
    }
  }
}
