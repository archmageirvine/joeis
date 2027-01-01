package irvine.oeis.a136;

import irvine.math.z.Z;

/**
 * A136183 a(n) = Sum_{k=1..d(n)-1} lcm(b(k), b(k+1)), where b(k) is the k-th positive divisor of n and d(n) = number of positive divisors of n.
 * @author Gregory Morse
 */
public class A136183 extends A136179 {

  /** Construct the sequence. */
  public A136183() {
    super(Z::lcm, Z::add, Z.ZERO);
  }
}
