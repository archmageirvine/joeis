package irvine.oeis.a159;

import irvine.oeis.gf.EgfSequence;

/**
 * A159662 Any number of necklaces made from n distinct colored beads then linearly arranged in a display case.
 *
 * E.g.f.: 1/(1-x/2-x^2/4+log(1-x)/2)
 * @author Georg Fischer
 */
public class A159662 extends EgfSequence {

  /** Construct the sequence. */
  public A159662() {
    super(0, "1/(((1-(x/2))-((x^2)/4))+(log((1-x))/2))");
  }
}
