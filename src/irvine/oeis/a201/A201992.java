package irvine.oeis.a201;

import java.util.TreeSet;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A201992 Numbers whose binary representations are found in the Thue-Morse sequence.
 * @author Gregory Morse
 */
public class A201992 extends Sequence0 {

  private final TreeSet<Z> mValues = new TreeSet<>();
  private final boolean mBinary;
  private int mLength = 0;

  /**
   * Construct the factor list.
   * @param binary use canonical binary notation instead of decimal digits 1 and 2
   */
  protected A201992(final boolean binary) {
    mBinary = binary;
    setOffset(binary ? 0 : 1);
  }

  /** Construct the sequence. */
  public A201992() {
    this(true);
  }

  @Override
  public Z next() {
    if (mValues.isEmpty()) {
      ++mLength;
      // Every factor fits in two adjacent substitution blocks, and all
      // four binary pairs occur in the word.
      final int width = Integer.highestOneBit(2 * mLength - 1);
      final StringBuilder block = new StringBuilder();
      final StringBuilder complement = new StringBuilder();
      for (int i = 0; i < width; ++i) {
        final int t = Functions.THUE_MORSE.i(i);
        block.append(mBinary ? t : t + 1);
        complement.append(mBinary ? 1 - t : 2 - t);
      }
      final String[] words = {block.toString(), complement.toString()};
      for (final String left : words) {
        for (final String right : words) {
          final String pair = left + right;
          for (int i = 0; i < width; ++i) {
            if (!mBinary || mLength == 1 || pair.charAt(i) == '1') {
              mValues.add(new Z(pair.substring(i, i + mLength), mBinary ? 2 : 10));
            }
          }
        }
      }
    }
    return mValues.pollFirst();
  }
}
