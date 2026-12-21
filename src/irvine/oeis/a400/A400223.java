package irvine.oeis.a400;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.oeis.cons.RapidRationalSum;

/**
 * A400223 Decimal expansion of -Sum_{k&gt;=1} (-1)^k / ((2*k-1)!)^2.
 * @author Gregory Morse
 */
public class A400223 extends RapidRationalSum {

  /** Construct the sequence. */
  public A400223() {
    super(0, 1, 1, k -> new Q((k & 1) == 1 ? 1 : -1, Functions.FACTORIAL.z(2L * k - 1).square()));
  }
}
