package irvine.oeis.a385;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.oeis.cons.RapidRationalSum;

/**
 * A385453 Decimal expansion of 6*Sum_{k&gt;=0} (-1)^k/(k! (k + 3)! 2^k).
 * @author Gregory Morse
 */
public class A385453 extends RapidRationalSum {

  /** Construct the sequence. */
  public A385453() {
    super(0, 0, 0, k -> new Q((k & 1) == 0 ? 6 : -6, Functions.FACTORIAL.z(k).multiply(Functions.FACTORIAL.z(k + 3)).shiftLeft(k)));
  }
}
