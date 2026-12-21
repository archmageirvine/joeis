package irvine.oeis.a331;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.cons.RapidRationalSum;

/**
 * A331372 Decimal expansion of Sum_{k&gt;=1} 1/(2^k - 3).
 * @author Gregory Morse
 */
public class A331372 extends RapidRationalSum {

  /** Construct the sequence. */
  public A331372() {
    super(0, 1, 2, k -> new Q(1, Z.ONE.shiftLeft(k).subtract(3)));
  }
}
