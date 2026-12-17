package irvine.oeis.a367;

import irvine.oeis.gf.EgfSequence;

/**
 * A367851 Expansion of e.g.f. 1/(1 - x + log(1 - 2*x)/2).
 * @author Georg Fischer
 */
public class A367851 extends EgfSequence {

  /** Construct the sequence. */
  public A367851() {
    super(0, "1/((1-x)+(log((1-(2*x)))/(2*x^0)))");
  }
}
