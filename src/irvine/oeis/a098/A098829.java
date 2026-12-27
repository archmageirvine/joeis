package irvine.oeis.a098;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.oeis.cons.RapidRationalSum;

/**
 * A098829 Decimal expansion of the infinite sum: each n-th prime number A000040(n) divided by each n-th Fibonacci number A000045(n), from n=1.
 * @author Gregory Morse
 */
public class A098829 extends RapidRationalSum {

  /** Construct the sequence. */
  public A098829() {
    super(2, 1, 20, k -> new Q(Functions.PRIME.z(k), Functions.FIBONACCI.z(k)));
  }
}
