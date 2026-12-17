package irvine.oeis.a191;

import irvine.oeis.gf.EgfSequence;

/**
 * A191351 E.g.f. (1+x+x^2)^(x+x^2).
 *
 * E.g.f.: (1+x+x^2)^(x+x^2)
 * @author Georg Fischer
 */
public class A191351 extends EgfSequence {

  /** Construct the sequence. */
  public A191351() {
    super(0, "exp((log(((1+x)+(x^2)))*(x+(x^2))))");
  }
}
