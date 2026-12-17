package irvine.oeis.a305;

import irvine.oeis.gf.EgfSequence;

/**
 * A305407 Expansion of e.g.f. 1/(1 + log(1 - x)*exp(x)).
 *
 * E.g.f.: 1/(1 + log(1 - x)*exp(x))
 * @author Georg Fischer
 */
public class A305407 extends EgfSequence {

  /** Construct the sequence. */
  public A305407() {
    super(0, "1/(1+(log((1-x))*exp(x)))");
  }
}
