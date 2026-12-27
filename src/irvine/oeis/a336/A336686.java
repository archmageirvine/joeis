package irvine.oeis.a336;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.cons.RapidRationalSum;

/**
 * A336686 Decimal expansion of Sum_{k&gt;=0} 1/(k!)!.
 * @author Gregory Morse
 */
public class A336686 extends RapidRationalSum {

  /** Construct the sequence. */
  public A336686() {
    super(1, 0, 2, k -> new Q(Z.ONE, Functions.FACTORIAL.z(Functions.FACTORIAL.z(k))));
  }
}
