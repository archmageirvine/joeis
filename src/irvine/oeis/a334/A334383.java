package irvine.oeis.a334;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.oeis.cons.RapidRationalSum;

/**
 * A334383 Decimal expansion of Sum_{k&gt;=0} (-1)^k/(2^k*(k!)^2).
 * @author Gregory Morse
 */
public class A334383 extends RapidRationalSum {

  /** Construct the sequence. */
  public A334383() {
    super(0, 0, 0, k -> new Q((k & 1) == 0 ? 1 : -1, Functions.FACTORIAL.z(k).square().shiftLeft(k)));
  }
}
