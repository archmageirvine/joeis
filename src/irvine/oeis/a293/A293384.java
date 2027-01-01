package irvine.oeis.a293;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.cons.RapidRationalSum;

/**
 * A293384 Decimal expansion of Sum_{n&gt;=1} -(-1)^n * 3^n / (n * 2^n * (3*2^(n-1) - 1)^n).
 * @author Gregory Morse
 */
public class A293384 extends RapidRationalSum {

  /** Construct the sequence. */
  public A293384() {
    super(0, 1, 3,
      k -> new Q(3, Z.THREE.shiftLeft(k).subtract(2)).pow(k).divide((k & 1) == 0 ? -k : k));
  }
}
