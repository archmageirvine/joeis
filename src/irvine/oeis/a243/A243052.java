package irvine.oeis.a243;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A243052 Integer sequence induced by second order Bulgarian solitaire operation on partition list A241918: a(n) = A241909(A243072(A241909(n))).
 * @author Gregory Morse
 */
public class A243052 extends Sequence1 {

  private long mN = 0;

  @Override
  public Z next() {
    return A243070.transformed(2, ++mN);
  }
}
