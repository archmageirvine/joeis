package irvine.oeis.a136;

import irvine.math.z.Z;

/**
 * A136180 a(n) = Sum_{k=1..d(n)-1} gcd(b(k), b(k+1)), where b(k) is the k-th positive divisor of n and d(n) is the number of positive divisors of n.
 * @author Gregory Morse
 */
public class A136180 extends A136179 {

  /** Construct the sequence. */
  public A136180() {
    super(Z::gcd, Z::add, Z.ZERO);
  }
}
