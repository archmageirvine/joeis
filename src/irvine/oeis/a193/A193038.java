package irvine.oeis.a193;

import irvine.oeis.a000.A000203;
import irvine.oeis.gf.AlternatingPowerSeries;

/**
 * A193038 G.f. A(x) satisfies: x = Sum_{n&gt;=1} x^n*A(-x)^sigma(n), where sigma(n) = sum of divisors of n (A000203).
 * @author Gregory Morse
 */
public class A193038 extends AlternatingPowerSeries {

  /** Construct the sequence. */
  public A193038() {
    super(new A000203());
  }
}
