package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012931 Tanh(tan(x)+log(x+1)) = 2*x - 1/2!*x^2 - 12/3!*x^3 + 42/4!*x^4 + 172/5!*x^5 - ...
 * @author Sean A. Irvine
 */
public class A012931 extends EgfSequence {

  /** Construct the sequence. */
  public A012931() {
    super(0, "tanh((tan(x)+log(1+x)))");
  }
}
