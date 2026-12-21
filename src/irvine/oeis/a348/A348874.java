package irvine.oeis.a348;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.oeis.cons.RapidRationalSum;

/**
 * A348874 Decimal expansion of Sum_{k&gt;=0} (-1)^k / (k!)^3.
 * @author Gregory Morse
 */
public class A348874 extends RapidRationalSum {

  /** Construct the sequence. */
  public A348874() {
    super(0, 0, 0, k -> new Q((k & 1) == 0 ? 1 : -1, Functions.FACTORIAL.z(k).pow(3)));
  }
}
