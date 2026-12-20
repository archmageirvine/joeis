package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009769 Expansion of tanh(log(1+1/x)).
 * @author Sean A. Irvine
 */
public class A009769 extends EgfSequence {

  /** Construct the sequence. */
  public A009769() {
    super(0, "(1+2*x)/(1+2*x+2*x^2)");
  }
}
