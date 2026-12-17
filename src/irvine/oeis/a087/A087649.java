package irvine.oeis.a087;

import irvine.oeis.gf.EgfSequence;

/**
 * A087649 a(n) = (1/2)*(Bell(n+2)-Bell(n+1)+Bell(n)).
 *
 * E.g.f.: exp(exp(x) - 1) * (exp(2*x) + 1) / 2
 * @author Georg Fischer
 */
public class A087649 extends EgfSequence {

  /** Construct the sequence. */
  public A087649() {
    super(0, "(exp((exp(x)-1))*(exp((2*x))+1))/2");
  }
}
