package irvine.oeis.a193;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.cons.RapidRationalSum;

/**
 * A193359 Decimal expansion of Sum_{n&gt;=1} 1/floor(2^n/n).
 * @author Gregory Morse
 */
public class A193359 extends RapidRationalSum {

  /** Construct the sequence. */
  public A193359() {
    super(1, 1, 3, k -> new Q(1, Z.ONE.shiftLeft(k).divide(k)));
  }
}
