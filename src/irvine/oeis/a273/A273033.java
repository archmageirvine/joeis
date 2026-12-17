package irvine.oeis.a273;

import irvine.oeis.gf.EgfSequence;

/**
 * A273033 Expansion of e.g.f. (sin(3*x) + sin(4*x)) / sin(7*x).
 * @author Georg Fischer
 */
public class A273033 extends EgfSequence {

  /** Construct the sequence. */
  public A273033() {
    super(0, 2, "cos(x/2)/cos(7*x/2)");
  }
}
