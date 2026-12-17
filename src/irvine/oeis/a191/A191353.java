package irvine.oeis.a191;

import irvine.oeis.gf.EgfSequence;

/**
 * A191353 E.g.f. (1+x)^(x+x^2).
 *
 * E.g.f.: (1+x)^(x+x^2)
 * @author Georg Fischer
 */
public class A191353 extends EgfSequence {

  /** Construct the sequence. */
  public A191353() {
    super(0, "exp((log((1+x))*(x+(x^2))))");
  }
}
