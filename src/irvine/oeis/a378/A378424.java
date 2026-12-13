package irvine.oeis.a378;

import irvine.math.series.Series;
import irvine.oeis.a000.A000108;
import irvine.oeis.transform.BinomialPowerInverse;

/**
 * A378424 Product_{n&gt;=1} (1+x^n)^a(n) = Sum_{k&gt;=0} C(k)*x^k, where C(k) = A000108(k).
 * @author Gregory Morse
 */
public class A378424 extends BinomialPowerInverse {

  /** Construct the sequence. */
  public A378424() {
    super(Series.create(new A000108()), true, 0);
  }
}
