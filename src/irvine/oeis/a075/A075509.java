package irvine.oeis.a075;

import irvine.oeis.gf.EgfSequence;

/**
 * A075509 Shifts one place left under 10th-order binomial transform.
 * @author Georg Fischer
 */
public class A075509 extends EgfSequence {

  /** Construct the sequence. */
  public A075509() {
    super(0, "exp((exp(10*x)-1)/10)");
  }
}
