package irvine.oeis.a185;

import irvine.oeis.gf.EgfSequence;

/**
 * A185324 E.g.f. log(1/(2-tan(x)-sec(x))).
 *
 * E.g.f.: log(1/(2-tan(x)-sec(x))
 * @author Georg Fischer
 */
public class A185324 extends EgfSequence {

  /** Construct the sequence. */
  public A185324() {
    super(0, "log((1/((2-tan(x))-sec(x))))");
  }
}
