package irvine.oeis.a193;

import irvine.oeis.a006.A006519;
import irvine.oeis.gf.AlternatingPowerSeries;

/**
 * A193036 G.f. A(x) satisfies: x = Sum_{n&gt;=1} x^n*A(-x)^A006519(n), where A006519(n) is the highest power of 2 dividing n.
 * @author Gregory Morse
 */
public class A193036 extends AlternatingPowerSeries {

  /** Construct the sequence. */
  public A193036() {
    super(new A006519());
  }
}
