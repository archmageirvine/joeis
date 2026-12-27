package irvine.oeis.a339;

import irvine.oeis.PolynomialFieldSequence;

/**
 * A339040 Number of unlabeled connected simple graphs with n edges rooted at two noninterchangeable vertices.
 * @author Georg Fischer
 */
public class A339040 extends PolynomialFieldSequence {

  /** Construct the sequence. */
  public A339040() {
    super(1, "[0, 1]", "x,B,x,C,/,x,D,^2,-", 0, 0, 1, 1, new A339063(), new A339063().unrooted(), new A339039());
  }
}
