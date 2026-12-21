package irvine.oeis.a192;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.cons.RapidRationalSum;

/**
 * A192265 Decimal expansion of Sum{k=1..infinity}{1/k^sigma(k)}.
 * @author Gregory Morse
 */
public class A192265 extends RapidRationalSum {

  /** Construct the sequence. */
  public A192265() {
    super(1, 1, -1, k -> new Q(1, Z.valueOf(k).pow(Functions.SIGMA1.z(k))));
  }
}
