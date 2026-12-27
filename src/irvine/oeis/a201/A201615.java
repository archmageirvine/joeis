package irvine.oeis.a201;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.oeis.cons.RapidRationalSum;

/**
 * A201615 Decimal expansion of Sum_{n&gt;=1} 1/F(n)^n, where F=A000045 (Fibonacci numbers).
 * @author Gregory Morse
 */
public class A201615 extends RapidRationalSum {

  /** Construct the sequence. */
  public A201615() {
    super(1, 1, 3, k -> new Q(1, Functions.FIBONACCI.z(k).pow(k)));
  }
}
