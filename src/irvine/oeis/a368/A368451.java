package irvine.oeis.a368;

import irvine.oeis.gf.EgfSequence;

/**
 * A368451 Expansion of e.g.f. exp(-x) / (1 + log(1 - 2*x)/2).
 * @author Georg Fischer
 */
public class A368451 extends EgfSequence {

  /** Construct the sequence. */
  public A368451() {
    super(0, "exp((0-x))/(1+(log((1-(2*x)))/2))");
  }
}
