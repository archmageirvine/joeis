package irvine.oeis.a397;

import irvine.math.q.Q;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.cons.RapidRationalSum;

/**
 * A397478 Decimal expansion of Sum_{k&gt;=0} binomial(2*k, k)/(2^(3*k)*(2*k+1)^4).
 * @author Gregory Morse
 */
public class A397478 extends RapidRationalSum {

  /** Construct the sequence. */
  public A397478() {
    super(1, 0, 0, k -> new Q(Binomial.binomial(2L * k, k), Z.valueOf(2L * k + 1).pow(4).shiftLeft(3L * k)));
  }
}
