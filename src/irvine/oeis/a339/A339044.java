package irvine.oeis.a339;

import irvine.oeis.PolynomialFieldSequence;

/**
 * A339044 Number of unlabeled connected simple graphs with n edges rooted at one oriented edge.
 * @author Georg Fischer
 */
public class A339044 extends PolynomialFieldSequence {

  /** Construct the sequence. */
  public A339044() {
    super(1, "[0, 1],[1, 1]", "x,B,<1,p1,x,C,*,/", 0, 0, 1, 1, new A339063(), new A339063().unrooted());
  }
}
