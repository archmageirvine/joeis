package irvine.oeis.a306;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.Sequence1;

/**
 * A306211 Concatenation of the current sequence with the lengths of the runs in the sequence, with a(1) = 1.
 * @author Gregory Morse
 */
public class A306211 extends Sequence1 implements DirectSequence {

  private final RunAppendWord mWord = new RunAppendWord();
  private Z mN = Z.ZERO;

  @Override
  public Z a(final Z n) {
    return mWord.entry(n);
  }

  @Override
  public Z a(final long n) {
    return a(Z.valueOf(n));
  }

  @Override
  public Z next() {
    mN = mN.add(1);
    return a(mN);
  }
}
