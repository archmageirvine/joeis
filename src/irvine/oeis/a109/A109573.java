package irvine.oeis.a109;

import irvine.oeis.gf.EgfSequence;

/**
 * A109573 E.g.f.: 2*x/(1+exp(-2*x)).
 *
 * E.g.f.: 2*x/(1+exp(-2*x))
 * @author Georg Fischer
 */
public class A109573 extends EgfSequence {

  /** Construct the sequence. */
  public A109573() {
    super(0, "(2*x)/(1+exp((-(2*x))))");
  }
}
