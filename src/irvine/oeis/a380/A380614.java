package irvine.oeis.a380;

import irvine.math.series.Series;
import irvine.oeis.a002.A002110;
import irvine.oeis.transform.BinomialPowerInverse;

/**
 * A380614 Product_{n&gt;=1} (1 + x^n)^a(n) = Sum_{n&gt;=0} prime(n)# * x^n.
 * @author Gregory Morse
 */
public class A380614 extends BinomialPowerInverse {

  /** Construct the sequence. */
  public A380614() {
    super(Series.create(new A002110()), true, 0);
  }
}
