package irvine.oeis.a308;

import irvine.oeis.gf.EgfSequence;

/**
 * A308520 Expansion of e.g.f. exp(x)*(1 + x + x^2/2)*(sec(x) + tan(x)).
 *
 * E.g.f.: exp(x)*(1 + x + x^2/2)*(sec(x) + tan(x))
 * @author Georg Fischer
 */
public class A308520 extends EgfSequence {

  /** Construct the sequence. */
  public A308520() {
    super(0, "(exp(x)*((1+x)+((x^2)/2)))*(sec(x)+tan(x))");
  }
}
