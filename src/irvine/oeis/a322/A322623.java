package irvine.oeis.a322;

import irvine.oeis.gf.EgfSequence;

/**
 * A322623 E.g.f.: (1 + sinh(x)) / (1 - sinh(x)).
 *
 * E.g.f.: (1 + sinh(x)) / (1 - sinh(x))
 * @author Georg Fischer
 */
public class A322623 extends EgfSequence {

  /** Construct the sequence. */
  public A322623() {
    super(0, "(1+sinh(x))/(1-sinh(x))");
  }
}
