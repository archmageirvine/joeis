package irvine.oeis.a226;

import irvine.oeis.gf.EgfSequence;

/**
 * A226226 Number of alignments of n points with no singleton cycles.
 *
 * E.g.f.: 1/(1+x-log(1/(1-x)))
 * @author Georg Fischer
 */
public class A226226 extends EgfSequence {

  /** Construct the sequence. */
  public A226226() {
    super(0, "1/((1+x)-log((1/(1-x))))");
  }
}
