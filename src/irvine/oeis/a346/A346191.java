package irvine.oeis.a346;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.cons.RapidRationalSum;

/**
 * A346191 Decimal expansion of Sum_{k&gt;=0} 1/(2^(2^(2*k) - 1)).
 * @author Gregory Morse
 */
public class A346191 extends RapidRationalSum {

  /** Construct the sequence. */
  public A346191() {
    super(1, 0, 0, k -> new Q(1, Z.ONE.shiftLeft((1L << (2 * k)) - 1)));
  }
}
