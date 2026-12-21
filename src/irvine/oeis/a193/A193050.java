package irvine.oeis.a193;

import irvine.oeis.a003.A003059;
import irvine.oeis.gf.AlternatingPowerSeries;

/**
 * A193050 G.f. A(x) satisfies: 1 = Sum_{n&gt;=0} x^n*A(-x)^A003059(n+1), where A003059 is defined by "n appears 2n-1 times.".
 * @author Gregory Morse
 */
public class A193050 extends AlternatingPowerSeries {

  /** Construct the sequence. */
  public A193050() {
    super(new A003059());
  }
}
