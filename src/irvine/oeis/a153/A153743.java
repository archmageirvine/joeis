package irvine.oeis.a153;

import irvine.oeis.gf.EgfSequence;

/**
 * A153743 Number of elements in wreath product C_4 wr S_n that alternate up/not-up with respect to a weak product ordering.
 * @author Georg Fischer
 */
public class A153743 extends EgfSequence {

  /** Construct the sequence. */
  public A153743() {
    super(1, "(6+6*sin(x)+18*x*cos(x)-9*x^2*sin(x)-x^3*cos(x))/(6*cos(x)-18*x*sin(x)-9*x^2*cos(x)+x^3*sin(x))");
  }
}
