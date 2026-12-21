package irvine.oeis.a269;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.oeis.cons.RapidRationalSum;

/**
 * A269991 Decimal expansion of Sum_{n &gt;= 1} 2^(1-n)/Fibonacci(n).
 * @author Gregory Morse
 */
public class A269991 extends RapidRationalSum {

  /** Construct the sequence. */
  public A269991() {
    super(1, 1, 1, k -> new Q(1, Functions.FIBONACCI.z(k).shiftLeft(k - 1)));
  }
}
