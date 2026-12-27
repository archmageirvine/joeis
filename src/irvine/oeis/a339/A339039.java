package irvine.oeis.a339;

import irvine.oeis.PolynomialFieldSequence;
import irvine.oeis.a053.A053419;

/**
 * A339039 Number of unlabeled connected simple graphs with n edges rooted at one distinguished vertex.
 * @author Georg Fischer
 */
public class A339039 extends PolynomialFieldSequence {

  /** Construct the sequence. */
  public A339039() {
    super(0, "[1]", "x,B,x,C,/", 0, 0, 1, 1, new A053419(), new A339063().unrooted());
  }
}
