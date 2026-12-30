package irvine.oeis.a243;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A243053 Integer sequence induced by third-order Bulgarian solitaire operation on partition list A241918: a(n) = A241909(A243073(A241909(n))).
 * @author Gregory Morse
 */
public class A243053 extends Sequence1 {

  private long mN = 0;

  @Override
  public Z next() {
    return A243070.transformed(3, ++mN);
  }
}
