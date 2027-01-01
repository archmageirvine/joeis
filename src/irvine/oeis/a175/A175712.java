package irvine.oeis.a175;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A175712 The third column of the Lucas Fibonacci sum of binomials A175685.
 * @author Gregory Morse
 */
public class A175712 extends Sequence0 {

  private final A175685 mA = new A175685();
  private int mN = -1;

  @Override
  public Z next() {
    return mA.a(++mN, 3);
  }
}
