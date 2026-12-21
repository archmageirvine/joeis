package irvine.oeis.a192;

import irvine.oeis.a001.A001650;
import irvine.oeis.gf.AlternatingPowerSeries;

/**
 * A192455 G.f. A(x) satisfies: 1 = Sum_{n&gt;=0} x^n*A(-x)^A001650(n+1), where A001650 is defined by "n appears n times (n odd).".
 * @author Gregory Morse
 */
public class A192455 extends AlternatingPowerSeries {

  /** Construct the sequence. */
  public A192455() {
    super(new A001650());
  }
}
