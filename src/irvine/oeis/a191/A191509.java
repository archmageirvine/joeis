package irvine.oeis.a191;

import irvine.oeis.gf.EgfSequence;

/**
 * A191509 E.g.f. exp(x*sqrt(1+sin(x)^2)).
 *
 * E.g.f.: exp(x*sqrt(1+sin(x)^2))
 * @author Georg Fischer
 */
public class A191509 extends EgfSequence {

  /** Construct the sequence. */
  public A191509() {
    super(0, "exp((x*sqrt((1+(sin(x)^2)))))");
  }
}
