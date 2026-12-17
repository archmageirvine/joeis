package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012753 tan(arctanh(x)*arcsinh(x))=2/2!*x^2+4/4!*x^4+398/6!*x^6+10344/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012753 extends EgfSequence {

  /** Construct the sequence. */
  public A012753() {
    super(0, 2, "tan((atanh(x)*asinh(x)))");
  }
}
