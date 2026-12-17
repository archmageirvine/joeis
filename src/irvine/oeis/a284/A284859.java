package irvine.oeis.a284;

import irvine.oeis.gf.EgfSequence;

/**
 * A284859 Row sums of the Sheffer triangle (exp(x), exp(3*x)-1) given in A282629.
 *
 * E.g.f.: exp(x)*exp(exp(3*x) -1)
 * @author Georg Fischer
 */
public class A284859 extends EgfSequence {

  /** Construct the sequence. */
  public A284859() {
    super(0, "exp(x)*exp((exp((3*x))-1))");
  }
}
