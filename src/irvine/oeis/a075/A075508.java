package irvine.oeis.a075;

import irvine.oeis.gf.EgfSequence;

/**
 * A075508 Shifts one place left under 9th-order binomial transform.
 * @author Georg Fischer
 */
public class A075508 extends EgfSequence {

  /** Construct the sequence. */
  public A075508() {
    super(0, "exp((exp(9*x)-1)/9)");
  }
}
