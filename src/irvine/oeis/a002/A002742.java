package irvine.oeis.a002;

import irvine.oeis.gf.EgfSequence;

/**
 * A002742 Logarithmic numbers.
 * @author Sean A. Irvine
 */
public class A002742 extends EgfSequence {

  /** Construct the sequence. */
  public A002742() {
    super(1, "(2*x/(1-x^2)+log(1-x^2))*exp(-x)");
  }
}
