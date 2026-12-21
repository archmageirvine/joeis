package irvine.oeis.a262;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.cons.RapidRationalSum;

/**
 * A262974 Decimal expansion of Sum_{n &gt; 0} (-1/n)^(n-1).
 * @author Gregory Morse
 */
public class A262974 extends RapidRationalSum {

  /** Construct the sequence. */
  public A262974() {
    super(0, 1, 1, k -> new Q((k & 1) == 1 ? 1 : -1, Z.valueOf(k).pow(k - 1)));
  }
}
