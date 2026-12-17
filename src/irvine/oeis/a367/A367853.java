package irvine.oeis.a367;

import irvine.oeis.gf.EgfSequence;

/**
 * A367853 Expansion of e.g.f. 1/(1 - x + log(1 - 4*x)/4).
 * @author Georg Fischer
 */
public class A367853 extends EgfSequence {

  /** Construct the sequence. */
  public A367853() {
    super(0, "1/((1-x)+(log((1-(4*x)))/(4*x^0)))");
  }
}
