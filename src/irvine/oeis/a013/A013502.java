package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013502 exp(sec(x)-cosh(x))=1+4/4!*x^4+60/6!*x^6+1944/8!*x^8+100920/10!*x^10...
 * @author Sean A. Irvine
 */
public class A013502 extends EgfSequence {

  /** Construct the sequence. */
  public A013502() {
    super(0, 2, "exp((sec(x)-cosh(x)))");
  }
}
