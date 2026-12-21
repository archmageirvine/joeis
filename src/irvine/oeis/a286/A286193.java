package irvine.oeis.a286;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.cons.RapidRationalSum;

/**
 * A286193 Decimal expansion of Sum_{n&gt;=1} 1/(n^n+n).
 * @author Gregory Morse
 */
public class A286193 extends RapidRationalSum {

  /** Construct the sequence. */
  public A286193() {
    super(0, 1, 1, k -> new Q(1, Z.valueOf(k).pow(k).add(k)));
  }
}
