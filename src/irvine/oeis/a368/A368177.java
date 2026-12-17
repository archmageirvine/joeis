package irvine.oeis.a368;

import irvine.oeis.gf.EgfSequence;

/**
 * A368177 Expansion of e.g.f. -log(1 - x * exp(3*x)).
 * @author Georg Fischer
 */
public class A368177 extends EgfSequence {

  /** Construct the sequence. */
  public A368177() {
    super(0, "0-log((1-(x*exp((3*x)))))");
  }
}
