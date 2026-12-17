package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012478 sec(cos(x)*sin(x))=1+1/2!*x^2-11/4!*x^4-83/6!*x^6+10505/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012478 extends EgfSequence {

  /** Construct the sequence. */
  public A012478() {
    super(0, 2, "sec((cos(x)*sin(x)))");
  }
}
