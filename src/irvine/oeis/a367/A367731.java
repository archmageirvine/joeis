package irvine.oeis.a367;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.oeis.cons.RapidRationalSum;

/**
 * A367731 Decimal expansion of Sum_{k&gt;=1} 1 / (k^2 * k!).
 * @author Gregory Morse
 */
public class A367731 extends RapidRationalSum {

  /** Construct the sequence. */
  public A367731() {
    super(1, 1, 1, k -> new Q(1, Functions.FACTORIAL.z(k).multiply((long) k * k)));
  }
}
