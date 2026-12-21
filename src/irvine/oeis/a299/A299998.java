package irvine.oeis.a299;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.cons.RapidRationalSum;

/**
 * A299998 Decimal expansion of Sum_{k&gt;=0} 1/2^(k*(k+1)/2).
 * @author Gregory Morse
 */
public class A299998 extends RapidRationalSum {

  /** Construct the sequence. */
  public A299998() {
    super(1, 0, 0, k -> new Q(1, Z.ONE.shiftLeft(k * (k + 1L) / 2)));
  }
}
