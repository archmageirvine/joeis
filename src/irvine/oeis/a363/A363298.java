package irvine.oeis.a363;

import irvine.math.z.Z;

/**
 * A363298 Number of refactorable unitary divisors of n.
 * @author Gregory Morse
 */
public class A363298 extends A363085 {

  @Override
  protected Z weight(final Z n, final Z d) {
    return Z.ONE;
  }
}
