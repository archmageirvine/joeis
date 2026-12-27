package irvine.oeis.a371;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.oeis.cons.RapidRationalSum;

/**
 * A371322 Decimal expansion of Sum_{k&gt;=1} 1/(2^k * Fibonacci(k!)).
 * @author Gregory Morse
 */
public class A371322 extends RapidRationalSum {

  /** Construct the sequence. */
  public A371322() {
    super(0, 1, 3, k -> new Q(1, Functions.FIBONACCI.z(Functions.FACTORIAL.l(k)).shiftLeft(k)));
  }
}
