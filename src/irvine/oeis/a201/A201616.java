package irvine.oeis.a201;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.oeis.cons.RapidRationalSum;

/**
 * A201616 Decimal expansion of Sum_{n = 1 .. infinity} (-1)^(n+1)/F(n)^n where F=A000045 is the Fibonacci sequence.
 * @author Gregory Morse
 */
public class A201616 extends RapidRationalSum {

  /** Construct the sequence. */
  public A201616() {
    super(0, 1, 3, k -> new Q((k & 1) == 0 ? -1 : 1, Functions.FIBONACCI.z(k).pow(k)));
  }
}
