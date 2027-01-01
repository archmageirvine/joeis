package irvine.oeis.a266;

import irvine.oeis.a082.A082284;
import irvine.oeis.a264.A264970;

/**
 * A266110 If A082284(n) = 0, a(n) = 0, otherwise a(n) = 1 + a(A082284(n)), where A082284(n) = smallest number k such that k - d(k) = n, or 0 if no such number exists, and d(n) = the number of divisors of n (A000005).
 * @author Gregory Morse
 */
public class A266110 extends A264970 {

  /** Construct the sequence. */
  public A266110() {
    super(new A082284());
  }
}
