package irvine.oeis.a368;

import irvine.oeis.gf.EgfSequence;

/**
 * A368237 Expansion of e.g.f. 1/(exp(-x) - 3*x).
 * @author Georg Fischer
 */
public class A368237 extends EgfSequence {

  /** Construct the sequence. */
  public A368237() {
    super(0, "1/(exp((0-x))-(3*x))");
  }
}
