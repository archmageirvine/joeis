package irvine.oeis.a370;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a137.A137564;

/**
 * A370748 a(0)=1; a(n) = sum of all previous terms, eliminating repeated digits (starting from the left).
 * @author Gregory Morse
 */
public class A370748 extends Sequence0 {

  private Z mSum = Z.ZERO;

  @Override
  public Z next() {
    final Z term = mSum.isZero() ? Z.ONE : A137564.removeDuplicates(mSum);
    mSum = mSum.add(term);
    return term;
  }
}
