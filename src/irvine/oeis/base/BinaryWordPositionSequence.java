package irvine.oeis.base;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.Sequence;

/**
 * Positions of binary words satisfying a condition. The words are encoded
 * in binary with an extra leading 1, so initial zeroes are not lost.
 * @author Gregory Morse
 */
public class BinaryWordPositionSequence extends FilterPositionSequence {

  /** Conditions on a nonempty binary word. */
  public enum Condition {
    /** Equal numbers of zeroes and ones. */
    BALANCED,
    /** More ones than zeroes. */
    MORE_ONES,
    /** More zeroes than ones. */
    MORE_ZEROES,
    /** Equal first and last symbols. */
    SAME_ENDS,
    /** Unequal first and last symbols. */
    DIFFERENT_ENDS,
    /** Last symbol is zero. */
    END_ZERO,
    /** Last symbol is one. */
    END_ONE,
    /** Begins and ends with zero. */
    ZERO_TO_ZERO,
    /** Begins with zero and ends with one. */
    ZERO_TO_ONE,
    /** Begins with one and ends with zero. */
    ONE_TO_ZERO,
    /** Begins and ends with one. */
    ONE_TO_ONE,
    /** Equal to its reversal. */
    PALINDROME,
    /** Difference of the symbol counts is odd. */
    ODD_BALANCE,
    /** Difference of the symbol counts is even. */
    EVEN_BALANCE;

    private boolean matches(final Z word) {
      final int length = word.bitLength() - 1;
      final boolean first = word.testBit(length - 1);
      final boolean last = word.isOdd();
      switch (this) {
        case BALANCED:
          return 2L * (word.bitCount() - 1) == length;
        case MORE_ONES:
          return 2L * (word.bitCount() - 1) > length;
        case MORE_ZEROES:
          return 2L * (word.bitCount() - 1) < length;
        case SAME_ENDS:
          return first == last;
        case DIFFERENT_ENDS:
          return first != last;
        case END_ZERO:
          return !last;
        case END_ONE:
          return last;
        case ZERO_TO_ZERO:
          return !first && !last;
        case ZERO_TO_ONE:
          return !first && last;
        case ONE_TO_ZERO:
          return first && !last;
        case ONE_TO_ONE:
          return first && last;
        case PALINDROME:
          for (int k = 0; k < length / 2; ++k) {
            if (word.testBit(k) != word.testBit(length - 1 - k)) {
              return false;
            }
          }
          return true;
        case ODD_BALANCE:
          return (length & 1) != 0;
        case EVEN_BALANCE:
          return (length & 1) == 0;
        default:
          throw new IllegalStateException();
      }
    }
  }

  /**
   * Construct a position sequence for an ordered sequence of words.
   * @param words encoded words in order, starting at position 1
   * @param condition condition for inclusion
   */
  protected BinaryWordPositionSequence(final Sequence words, final Condition condition) {
    super(1, words, condition::matches);
  }
}
