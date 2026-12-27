package irvine.oeis.a303;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.cons.RapidRationalSum;

/**
 * A303560 Decimal expansion of constant A = Sum_{n&gt;=1} 1 / (2^n - 1)^n.
 * @author Gregory Morse
 */
public class A303560 extends RapidRationalSum {

  /** Construct the sequence. */
  public A303560() {
    super(1, 1, 1, k -> new Q(Z.ONE, Z.ONE.shiftLeft(k).subtract(1).pow(k)));
  }
}
