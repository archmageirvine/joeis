package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012757 tan(arctanh(x)^2) = 2/2!*x^2 + 16/4!*x^4 + 608/6!*x^6 + 43776/8!*x^8 + ...
 * @author Sean A. Irvine
 */
public class A012757 extends EgfSequence {

  /** Construct the sequence. */
  public A012757() {
    super(0, 2, "tan((atanh(x)^2))");
  }
}
