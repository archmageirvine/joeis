package irvine.oeis.a285;

import irvine.oeis.gf.EgfSequence;

/**
 * A285064 Row sums of Sheffer triangle S2[4,1] = A285061.
 *
 * E.g.f.: exp(x)*exp(exp(4*x) - 1)
 * @author Georg Fischer
 */
public class A285064 extends EgfSequence {

  /** Construct the sequence. */
  public A285064() {
    super(0, "exp(x)*exp((exp((4*x))-1))");
  }
}
