package irvine.oeis.a369;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.cons.RapidRationalSum;

/**
 * A369508 Decimal expansion of Sum_{n&gt;=1} prime(n)*(-1/2)^n  (negated).
 * @author Gregory Morse
 */
public class A369508 extends RapidRationalSum {

  /** Construct the sequence. */
  public A369508() {
    super(0, 1, -1, k -> new Q(Functions.PRIME.z(k).multiply((k & 1) == 1 ? 1 : -1), Z.ONE.shiftLeft(k)));
  }
}
