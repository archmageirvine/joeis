package irvine.oeis.a346;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.cons.RapidRationalSum;

/**
 * A346192 Decimal expansion of Sum_{k&gt;=0} 1/(2^(2^k)*(2^(2^k) - 1)).
 * @author Gregory Morse
 */
public class A346192 extends RapidRationalSum {

  /** Construct the sequence. */
  public A346192() {
    super(0, 0, 0, k -> new Q(1, Z.ONE.shiftLeft(1L << k).subtract(1).shiftLeft(1L << k)));
  }
}
