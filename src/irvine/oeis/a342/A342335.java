package irvine.oeis.a342;

import irvine.oeis.recur.NeighborRestrictedCompositions;

/**
 * A342335 Number of compositions of n with all adjacent parts (x, y) satisfying x &gt;= 2y or y = 2x.
 * @author Gregory Morse
 */
public class A342335 extends NeighborRestrictedCompositions {

  /** Construct the sequence. */
  public A342335() {
    super(Rule.OUTSIDE_ONE_CLOSED);
  }
}
