package irvine.oeis.a367;

import irvine.oeis.gf.EgfSequence;

/**
 * A367852 Expansion of e.g.f. 1/(1 - x + log(1 - 3*x)/3).
 * @author Georg Fischer
 */
public class A367852 extends EgfSequence {

  /** Construct the sequence. */
  public A367852() {
    super(0, "1/((1-x)+(log((1-(3*x)))/(3*x^0)))");
  }
}
