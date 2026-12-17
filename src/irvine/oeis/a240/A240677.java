package irvine.oeis.a240;

import irvine.oeis.gf.EgfSequence;

/**
 * A240677 a(n) = 6*Zeta(1-n)*n*(2^n-1) - Zeta(-n)*(n+1)*(2^(n+2)-2), for n = 0 the limit is understood.
 *
 * E.g.f.: -2*exp(x)*(2*x+exp(x)*(3*x-1)-1)/(exp(x)+1)^2
 * @author Georg Fischer
 */
public class A240677 extends EgfSequence {

  /** Construct the sequence. */
  public A240677() {
    super(0, "-(((2*exp(x))*(((2*x)+(exp(x)*((3*x)-1)))-1))/((exp(x)+1)^2))");
  }
}
