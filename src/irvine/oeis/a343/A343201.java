package irvine.oeis.a343;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.oeis.a002.A002034;
import irvine.oeis.cons.RapidRationalSum;

/**
 * A343201 Decimal expansion of Sum_{n&gt;=1} (-1)^(n+1)*K(n)/n!, where K(n) is the Kempner function (A002034).
 * @author Gregory Morse
 */
public class A343201 extends RapidRationalSum {

  private static final A002034 KEMPNER = new A002034();

  /** Construct the sequence. */
  public A343201() {
    super(0, 1, 2, k -> new Q(KEMPNER.a(k).multiply((k & 1) == 0 ? -1 : 1), Functions.FACTORIAL.z(k)));
  }
}
