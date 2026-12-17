package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012012 sec(sin(sin(x)))=1+1/2!*x^2-3/4!*x^4-27/6!*x^6+1145/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012012 extends EgfSequence {

  /** Construct the sequence. */
  public A012012() {
    super(0, 2, "sec(sin(sin(x)))");
  }
}
