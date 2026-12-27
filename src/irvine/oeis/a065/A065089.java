package irvine.oeis.a065;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A065089 Volume (multiplied by 3) of polyhedron formed by points (i,j,k) in Z^3 with i^2+j^2+k^2 = n^2.
 * @author Gregory Morse
 */
public class A065089 extends Sequence0 {

  private int mN = -1;

  @Override
  public Z next() {
    ++mN;
    return A065984.volume(Math.multiplyExact(mN, mN));
  }
}
