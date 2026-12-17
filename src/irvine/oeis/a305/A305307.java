package irvine.oeis.a305;

import irvine.oeis.gf.EgfSequence;

/**
 * A305307 Expansion of e.g.f. 1/(1 - log(1 + x)/(1 - x)).
 *
 * E.g.f.: 1/(1 - log(1 + x)/(1 - x))
 * @author Georg Fischer
 */
public class A305307 extends EgfSequence {

  /** Construct the sequence. */
  public A305307() {
    super(0, "1/(1-(log((1+x))/(1-x)))");
  }
}
