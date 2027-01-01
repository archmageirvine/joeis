package irvine.oeis.a175;

import irvine.math.z.Z;

/**
 * A175068 a(n) = product of perfect divisors of n.
 * @author Gregory Morse
 */
public class A175068 extends A175067 {

  /** Construct the sequence. */
  public A175068() {
    super(Z::multiply);
  }
}
