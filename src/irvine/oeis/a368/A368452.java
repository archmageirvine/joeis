package irvine.oeis.a368;

import irvine.oeis.gf.EgfSequence;

/**
 * A368452 Expansion of e.g.f. exp(-x) / (1 + log(1 - 3*x)/3).
 * @author Georg Fischer
 */
public class A368452 extends EgfSequence {

  /** Construct the sequence. */
  public A368452() {
    super(0, "exp((0-x))/(1+(log((1-(3*x)))/3))");
  }
}
