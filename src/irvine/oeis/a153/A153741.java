package irvine.oeis.a153;

import irvine.oeis.gf.EgfSequence;

/**
 * A153741 Number of elements in wreath product C_2 wr S_n that alternate up/not-up with respect to a weak product ordering.
 *
 * E.g.f.: (1 + sin(x) + x*cos(x))/(cos(x) - x*sin(x))
 * @author Georg Fischer
 */
public class A153741 extends EgfSequence {

  /** Construct the sequence. */
  public A153741() {
    super(1, "((1+sin(x))+(x*cos(x)))/(cos(x)-(x*sin(x)))");
  }
}
