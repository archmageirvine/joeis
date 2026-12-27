package irvine.oeis.a342;

import irvine.oeis.recur.NeighborRestrictedCompositions;

/**
 * A342332 Number of compositions of n with all adjacent parts (x, y) satisfying x &gt; 2y or y &gt; 2x.
 * @author Gregory Morse
 */
public class A342332 extends NeighborRestrictedCompositions {

  /** Construct the sequence. */
  public A342332() {
    super(Rule.OUTSIDE_STRICT);
  }
}
