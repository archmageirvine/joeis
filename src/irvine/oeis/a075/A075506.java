package irvine.oeis.a075;

import irvine.oeis.gf.EgfSequence;

/**
 * A075506 Shifts one place left under 7th-order binomial transform.
 * @author Georg Fischer
 */
public class A075506 extends EgfSequence {

  /** Construct the sequence. */
  public A075506() {
    super(0, "exp((exp(7*x)-1)/7)");
  }
}
