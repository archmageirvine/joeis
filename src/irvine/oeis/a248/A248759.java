package irvine.oeis.a248;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.oeis.cons.RapidRationalSum;

/**
 * A248759 Decimal expansion of sum_{n&gt;=1} n!/(3n)!.
 * @author Gregory Morse
 */
public class A248759 extends RapidRationalSum {

  /** Construct the sequence. */
  public A248759() {
    super(0, 1, 1,
      k -> new Q(Functions.FACTORIAL.z(k), Functions.FACTORIAL.z(3 * k)));
  }
}
