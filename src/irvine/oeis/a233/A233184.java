package irvine.oeis.a233;

import java.util.function.IntFunction;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.util.string.English;

/**
 * A233184 a(n) is the least number larger than the total number of letters in the English names for all terms up to and including a(n).
 * @author Gregory Morse
 */
public class A233184 extends Sequence1 {

  private final IntFunction<String> mName;
  private final boolean mStrict;
  private int mN = 0;
  private long mLength = 0;

  /**
   * Construct the sequence.
   * @param name number name with the characters to be counted
   * @param strict whether to require strict inequality
   */
  protected A233184(final IntFunction<String> name, final boolean strict) {
    mName = name;
    mStrict = strict;
  }

  /** Construct the sequence. */
  public A233184() {
    this(English.SINGLETON::toRawText, true);
  }

  @Override
  public Z next() {
    while (true) {
      final long length = mLength + mName.apply(++mN).length();
      if (mStrict ? mN > length : mN >= length) {
        mLength = length;
        return Z.valueOf(mN);
      }
    }
  }
}
