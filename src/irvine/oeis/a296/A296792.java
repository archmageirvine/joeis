package irvine.oeis.a296;

import irvine.oeis.gf.EgfSequence;

/**
 * A296792 Expansion of e.g.f. (sec(x) + tan(x))/sqrt(1 - 2*x).
 *
 * E.g.f.: (sec(x) + tan(x))/sqrt(1 - 2*x)
 * @author Georg Fischer
 */
public class A296792 extends EgfSequence {

  /** Construct the sequence. */
  public A296792() {
    super(0, "(sec(x)+tan(x))/sqrt((1-(2*x)))");
  }
}
