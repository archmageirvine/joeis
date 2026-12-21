package irvine.oeis.a238;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.cons.RapidRationalSum;

/**
 * A238270 Decimal expansion of Sum_{n&gt;=1} mu(n)/2^n.
 * @author Gregory Morse
 */
public class A238270 extends RapidRationalSum {

  /** Construct the sequence. */
  public A238270() {
    super(0, 1, -1, k -> new Q(Functions.MOBIUS.z(k), Z.ONE.shiftLeft(k)));
  }
}
