package irvine.oeis.a372;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.cons.EulerAlternatingSum;

/**
 * A372366 Decimal expansion of Sum_{k&gt;=0} (-1)^k*k / (k^3+1).
 * @author Gregory Morse
 */
public class A372366 extends EulerAlternatingSum {

  /** Construct the sequence. */
  public A372366() {
    super(0, 0, k -> new Q(k, Z.valueOf(k).pow(3).add(1)));
  }
}
