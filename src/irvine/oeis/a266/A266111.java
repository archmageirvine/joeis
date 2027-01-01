package irvine.oeis.a266;

import irvine.math.z.Z;

/**
 * A266111 If A082284(n) = 0, a(n) = 1, otherwise a(n) = 1 + a(A082284(n)), where A082284(n) = smallest number k such that k - d(k) = n, or 0 if no such number exists, and d(n) = the number of divisors of n (A000005).
 * @author Gregory Morse
 */
public class A266111 extends A266110 {

  @Override
  public Z next() {
    return super.next().add(1);
  }
}
