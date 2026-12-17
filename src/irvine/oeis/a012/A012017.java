package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012017 sec(sin(tan(x)))=1+1/2!*x^2+9/4!*x^4+153/6!*x^6+2993/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012017 extends EgfSequence {

  /** Construct the sequence. */
  public A012017() {
    super(0, 2, "sec(sin(tan(x)))");
  }
}
