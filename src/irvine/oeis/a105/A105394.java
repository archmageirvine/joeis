package irvine.oeis.a105;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.oeis.cons.RapidRationalSum;

/**
 * A105394 Decimal expansion of sum of reciprocals of squares of Lucas numbers.
 * @author Gregory Morse
 */
public class A105394 extends RapidRationalSum {

  /** Construct the sequence. */
  public A105394() {
    super(1, 1, 3, k -> new Q(1, Functions.LUCAS.z(k).square()));
  }
}
