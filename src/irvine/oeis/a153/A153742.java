package irvine.oeis.a153;

import irvine.oeis.gf.EgfSequence;

/**
 * A153742 Number of elements in wreath product C_3 wr S_n that alternate up/not-up with respect to a weak product ordering.
 *
 * E.g.f.: (2 + 2*sin(x) + 4*x*cos(x) - x^2*sin(x))/(2*cos(x) - 4*x*sin(x) -x^2*cos(x))
 * @author Georg Fischer
 */
public class A153742 extends EgfSequence {

  /** Construct the sequence. */
  public A153742() {
    super(1, "(((2+(2*sin(x)))+((4*x)*cos(x)))-((x^2)*sin(x)))/(((2*cos(x))-((4*x)*sin(x)))-((x^2)*cos(x)))");
  }
}
