package irvine.oeis.a092;

import irvine.factor.prime.AlmostPrimeCount;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A092479 T(n,k) is the number of numbers &lt;= 2^n having exactly k prime factors (with repetitions), 0&lt;=k&lt;=n, triangle read by rows.
 * @author Gregory Morse
 */
public class A092479 extends LambdaTriangle {

  /** Construct the sequence. */
  public A092479() {
    super(0, (n, k) -> AlmostPrimeCount.count(Z.ONE.shiftLeft(n), k));
  }
}
