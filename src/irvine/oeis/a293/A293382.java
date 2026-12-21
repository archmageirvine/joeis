package irvine.oeis.a293;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.cons.RapidRationalSum;

/**
 * A293382 Decimal expansion of Sum_{n&gt;=1} -(-1)^n * 2^n / (n * (2*3^n - 1)^n).
 * @author Gregory Morse
 */
public class A293382 extends RapidRationalSum {

  /** Construct the sequence. */
  public A293382() {
    super(0, 1, 2, k -> new Q(Z.valueOf(-2).pow(k).negate(), Z.THREE.pow(k).multiply2().subtract(1).pow(k).multiply(k)));
  }
}
