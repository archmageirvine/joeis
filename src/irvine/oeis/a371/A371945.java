package irvine.oeis.a371;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.cons.EulerAlternatingSum;

/**
 * A371945 Decimal expansion of Sum_{k&gt;=0} (-1)^k / (k^3 + 1).
 * @author Gregory Morse
 */
public class A371945 extends EulerAlternatingSum {

  /** Construct the sequence. */
  public A371945() {
    super(0, 0, k -> new Q(1, Z.valueOf(k).pow(3).add(1)));
  }
}
