package irvine.oeis.a243;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A243073 Third-order Bulgarian solitaire operation on partition list A112798: a(1) = 1, a(n) = A000040(A001222(n)) * A243072(A064989(n)).
 * @author Gregory Morse
 */
public class A243073 extends Sequence1 {

  private long mN = 0;

  @Override
  public Z next() {
    return A243070.solitaire(3, Z.valueOf(++mN));
  }
}
