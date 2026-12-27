package irvine.oeis.a343;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.oeis.cons.RapidRationalSum;

/**
 * A343202 Decimal expansion of Sum_{k&gt;=0} 1/(k! * Fibonacci(2^k)).
 * @author Gregory Morse
 */
public class A343202 extends RapidRationalSum {

  /** Construct the sequence. */
  public A343202() {
    super(1, 0, 3, k -> new Q(1, Functions.FACTORIAL.z(k).multiply(Functions.FIBONACCI.z(1L << k))));
  }
}
