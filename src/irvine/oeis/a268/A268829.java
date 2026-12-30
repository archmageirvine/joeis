package irvine.oeis.a268;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a269.A269158;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A268829 Square array A(row,col) = B(row,(2*col)-1), where B(p,q) = 0 if gcd(p,q) &gt; 1, and 1 + 2*F(p,q) otherwise, where F is defined as in A269158. Array is read by descending antidiagonals as A(1,1), A(1,2), A(2,1), A(1,3), A(2,2), A(3,1), ...
 * @author Gregory Morse
 */
public class A268829 extends LambdaTriangle {

  /** Construct the sequence. */
  public A268829() {
    super(1, (n, k) -> {
      final long p = k + 1L;
      final long q = 2L * (n - k) + 1;
      return Functions.GCD.l(p, q) == 1 ? Z.valueOf(2 * A269158.f(p, q) + 1) : Z.ZERO;
    });
  }
}
