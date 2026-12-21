package irvine.oeis.a275;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.cons.RapidRationalSum;

/**
 * A275975 Decimal expansion of Sum_{k&gt;=0}((-1)^k/2^(2^k)).
 * @author Gregory Morse
 */
public class A275975 extends RapidRationalSum {

  /** Construct the sequence. */
  public A275975() {
    super(0, 0, 0, k -> new Q((k & 1) == 0 ? 1 : -1, Z.ONE.shiftLeft(1L << k)));
  }
}
