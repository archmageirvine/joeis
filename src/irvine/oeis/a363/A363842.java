package irvine.oeis.a363;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.cons.RapidRationalSum;

/**
 * A363842 Decimal expansion of Sum_{k&gt;=0} 1/(k!)!^2.
 * @author Gregory Morse
 */
public class A363842 extends RapidRationalSum {

  /** Construct the sequence. */
  public A363842() {
    super(1, 0, 2, k -> new Q(Z.ONE, Functions.FACTORIAL.z(Functions.FACTORIAL.z(k)).square()));
  }
}
