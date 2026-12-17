package irvine.oeis.a215;

import irvine.oeis.gf.EgfSequence;

/**
 * A215916 The total number of components (cycles) in all alignments.
 *
 * E.g.f.: log(1/(1-x))/(1-log(1/(1-x)))^2
 * @author Georg Fischer
 */
public class A215916 extends EgfSequence {

  /** Construct the sequence. */
  public A215916() {
    super(0, "log((1/(1-x)))/((1-log((1/(1-x))))^2)");
  }
}
