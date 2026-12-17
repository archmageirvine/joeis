package irvine.oeis.a072;

import irvine.oeis.gf.EgfSequence;

/**
 * A072597 Expansion of 1/(exp(-x) - x) as exponential generating function.
 *
 * E.g.f.: 1 / (exp(-x) - x)
 * @author Georg Fischer
 */
public class A072597 extends EgfSequence {

  /** Construct the sequence. */
  public A072597() {
    super(0, "1/(exp((-x))-x)");
  }
}
