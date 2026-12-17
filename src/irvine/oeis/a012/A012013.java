package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012013 sech(sin(sin(x)))=1-1/2!*x^2+13/4!*x^4-373/6!*x^6+19545/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012013 extends EgfSequence {

  /** Construct the sequence. */
  public A012013() {
    super(0, 2, "sech(sin(sin(x)))");
  }
}
