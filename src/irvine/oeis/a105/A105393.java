package irvine.oeis.a105;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.oeis.cons.RapidRationalSum;

/**
 * A105393 Decimal expansion of sum of reciprocals of squares of Fibonacci numbers.
 * @author Gregory Morse
 */
public class A105393 extends RapidRationalSum {

  /** Construct the sequence. */
  public A105393() {
    super(1, 1, 3, k -> new Q(1, Functions.FIBONACCI.z(k).square()));
  }
}
