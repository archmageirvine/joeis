package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013565 E.g.f. arctanh(log(x+1)/exp(x)).
 * @author Sean A. Irvine
 */
public class A013565 extends EgfSequence {

  /** Construct the sequence. */
  public A013565() {
    super(1, "atanh((log(1+x)/exp(x)))");
  }
}
