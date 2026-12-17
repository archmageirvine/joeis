package irvine.oeis.a191;

import irvine.oeis.gf.EgfSequence;

/**
 * A191462 E.g.f. (1+x)^(1+x^2+x^4).
 *
 * E.g.f.: (1+x)^(1+x^2+x^4)
 * @author Georg Fischer
 */
public class A191462 extends EgfSequence {

  /** Construct the sequence. */
  public A191462() {
    super(0, "exp((log((1+x))*((1+x^2)+(x^4))))");
  }
}
