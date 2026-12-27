package irvine.oeis.a342;

import irvine.oeis.recur.NeighborRestrictedCompositions;

/**
 * A342336 Number of compositions of n with all adjacent parts (x, y) satisfying x &gt; 2y or y = 2x.
 * @author Gregory Morse
 */
public class A342336 extends NeighborRestrictedCompositions {

  /** Construct the sequence. */
  public A342336() {
    super(Rule.OUTSIDE_ONE_STRICT);
  }
}
