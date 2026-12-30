package irvine.oeis.a045;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence0;
import irvine.oeis.a002.A002212;
import irvine.oeis.a039.A039658;

/**
 * A045903 Number of nonisomorphic systems of catafusenes in an example in Cyvin et al. (1994) with two appendages to the core indexed by the total number of hexagons in the appendages.
 * @author Gregory Morse
 */
public class A045903 extends Sequence0 {

  private final Sequence mOrdered = new A045445();
  private final Sequence mSymmetric = new A039658();
  private final Sequence mSingle = new A002212().skip();
  private int mN = -1;

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ZERO;
    }
    // Two occupied sites on a square: adjacent or opposite.
    final Z pairs = mOrdered.next().multiply(3).add(mSymmetric.next()).divide(4);
    return (mN & 1) == 0 ? pairs.add(mSingle.next()) : pairs;
  }
}
