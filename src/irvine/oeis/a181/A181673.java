package irvine.oeis.a181;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.cons.RapidRationalSum;

/**
 * A181673 Decimal expansion of Sum_{n&gt;=1} moebius(n)*(1/10)^n.
 * @author Gregory Morse
 */
public class A181673 extends RapidRationalSum {

  /** Construct the sequence. */
  public A181673() {
    super(0, 1, -1, k -> new Q(Functions.MOBIUS.z(k), Z.TEN.pow(k)));
  }
}
