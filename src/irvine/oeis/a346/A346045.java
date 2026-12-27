package irvine.oeis.a346;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.a003.A003266;
import irvine.oeis.cons.RapidRationalSum;

/**
 * A346045 Decimal expansion of Sum_{k&gt;=0} 1/(k! * A003266(k)).
 * @author Gregory Morse
 */
public class A346045 extends RapidRationalSum {

  private static final A003266 PRODUCT = new A003266();

  /** Construct the sequence. */
  public A346045() {
    super(1, 0, 2, k -> new Q(Z.ONE, Functions.FACTORIAL.z(k).multiply(PRODUCT.a(k))));
  }
}
