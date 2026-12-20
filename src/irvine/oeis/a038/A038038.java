package irvine.oeis.a038;

import irvine.oeis.gf.EgfSequence;

/**
 * A038038 Number of labeled dyslexic rooted compound windmills with n nodes.
 * @author Sean A. Irvine
 */
public class A038038 extends EgfSequence {

  /** Construct the sequence. */
  public A038038() {
    super(1, "reversion(2*x/(2+x+x^2/2-log(1-x)))");
  }
}
