package irvine.oeis.a193;

import irvine.oeis.a002.A002024;
import irvine.oeis.gf.AlternatingPowerSeries;

/**
 * A193039 G.f. A(x) satisfies: 1 = Sum_{n&gt;=0} x^n*A(-x)^A002024(n+1), where A002024 is defined as "n appears n times.".
 * @author Gregory Morse
 */
public class A193039 extends AlternatingPowerSeries {

  /** Construct the sequence. */
  public A193039() {
    super(new A002024());
  }
}
