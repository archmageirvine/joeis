package irvine.oeis.a193;

import irvine.oeis.a131.A131507;
import irvine.oeis.gf.AlternatingPowerSeries;

/**
 * A193040 G.f. A(x) satisfies: 1 = Sum_{n&gt;=0} x^n*A(-x)^A131507(n), where A131507 is defined as "2*n+1 appears n+1 times.".
 * @author Gregory Morse
 */
public class A193040 extends AlternatingPowerSeries {

  /** Construct the sequence. */
  public A193040() {
    super(new A131507());
  }
}
