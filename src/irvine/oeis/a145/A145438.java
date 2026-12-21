package irvine.oeis.a145;

import irvine.math.q.Q;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.cons.RapidRationalSum;

/**
 * A145438 Decimal expansion of Sum_{n=1..inf} 1/(n^3*binomial(2n,n)).
 * @author Gregory Morse
 */
public class A145438 extends RapidRationalSum {

  /** Construct the sequence. */
  public A145438() {
    super(0, 1, 1, k -> new Q(1, Binomial.binomial(2L * k, k).multiply(Z.valueOf(k).pow(3))));
  }
}
