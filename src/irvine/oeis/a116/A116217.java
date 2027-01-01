package irvine.oeis.a116;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.cons.RapidRationalSum;

/**
 * A116217 Decimal expansion of constant Sum_{i,j,k=1..inf} 1/2^(i*j*k).
 * @author Gregory Morse
 */
public class A116217 extends RapidRationalSum {

  /** Construct the sequence. */
  public A116217() {
    super(1, 1, -1,
      k -> new Q(Functions.SIGMA0.z(k), Z.ONE.shiftLeft(k).subtract(1)));
  }
}
