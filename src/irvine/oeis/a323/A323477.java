package irvine.oeis.a323;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a306.RunAppendWord;

/**
 * A323477 Successive generations of A306211, in compressed notation.
 * @author Gregory Morse
 */
public class A323477 extends Sequence1 {

  private final RunAppendWord mWord = new RunAppendWord();
  private final boolean mSuffix;

  /** Construct the sequence. */
  public A323477() {
    this(false);
  }

  protected A323477(final boolean suffix) {
    mSuffix = suffix;
  }

  @Override
  public Z next() {
    final Z result = mWord.concatenate(mSuffix);
    mWord.advance();
    return result;
  }
}
