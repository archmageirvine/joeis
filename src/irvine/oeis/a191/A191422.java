package irvine.oeis.a191;

import irvine.oeis.gf.EgfSequence;

/**
 * A191422 Expansion of e.g.f. (1 + x + x^2)^x.
 *
 * E.g.f.: (1 + x + x^2)^x
 * @author Georg Fischer
 */
public class A191422 extends EgfSequence {

  /** Construct the sequence. */
  public A191422() {
    super(0, "exp((log(((1+x)+(x^2)))*x))");
  }
}
