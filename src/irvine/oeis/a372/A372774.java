package irvine.oeis.a372;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.oeis.cons.RapidRationalSum;

/**
 * A372774 Decimal expansion of Sum_{k&gt;=0} (-1)^k*(2*k + 1)!/(3*k + 1)!.
 * @author Gregory Morse
 */
public class A372774 extends RapidRationalSum {

  /** Construct the sequence. */
  public A372774() {
    super(0, 0, 1, k -> new Q((k & 1) == 0 ? Functions.FACTORIAL.z(2L * k + 1) : Functions.FACTORIAL.z(2L * k + 1).negate(), Functions.FACTORIAL.z(3L * k + 1)));
  }
}
