package irvine.oeis.a229;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A229002 Total sum of the n-th powers of lengths of ascending runs in all permutations of [n].
 * @author Gregory Morse
 */
public class A229002 extends Sequence0 {

  private final A229001 mMoments = new A229001();
  private int mN = -1;

  @Override
  public Z next() {
    ++mN;
    return mMoments.moment(mN, mN);
  }
}
