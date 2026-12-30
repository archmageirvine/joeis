package irvine.oeis.a363;

import irvine.math.z.Z;

/**
 * A363318 Total distance from n to each of its refactorable unitary divisors.
 * @author Gregory Morse
 */
public class A363318 extends A363085 {

  @Override
  protected Z weight(final Z n, final Z d) {
    return n.subtract(d);
  }
}
