package irvine.oeis.a124;

import irvine.oeis.gf.EgfSequence;

/**
 * A124211 E.g.f.: exp(-2*(exp(exp(-x/(2*x-1))-1)-1)/(-2+exp(exp(-x/(2*x-1))-1))).
 *
 * E.g.f.: exp(-2*(exp(exp(-x/(2*x-1))-1)-1)/(-2+exp(exp(-x/(2*x-1))-1)))
 * @author Georg Fischer
 */
public class A124211 extends EgfSequence {

  /** Construct the sequence. */
  public A124211() {
    super(0, "exp((-((2*(exp((exp((-(x/((2*x)-1))))-1))-1))/((-2)+exp((exp((-(x/((2*x)-1))))-1))))))");
  }
}
