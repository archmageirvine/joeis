package irvine.oeis.a075;

import irvine.oeis.gf.EgfSequence;

/**
 * A075507 Shifts one place left under 8th-order binomial transform.
 * @author Georg Fischer
 */
public class A075507 extends EgfSequence {

  /** Construct the sequence. */
  public A075507() {
    super(0, "exp((exp(8*x)-1)/8)");
  }
}
