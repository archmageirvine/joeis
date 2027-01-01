package irvine.oeis.a305;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A305731 Number of irreducible integer partitions of n.
 * @author Gregory Morse
 */
public class A305731 extends Sequence0 {

  private final A305563 mA = new A305563();
  private int mN = -1;

  @Override
  public Z next() {
    return ++mN == 0 ? Z.ONE : Functions.PARTITIONS.z(mN).subtract(mA.next());
  }
}
