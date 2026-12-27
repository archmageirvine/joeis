package irvine.oeis.a342;

import irvine.oeis.recur.NeighborRestrictedCompositions;

/**
 * A342338 Number of compositions of n with all adjacent parts (x, y) satisfying x &lt; 2y and y &lt;= 2x.
 * @author Gregory Morse
 */
public class A342338 extends NeighborRestrictedCompositions {

  /** Construct the sequence. */
  public A342338() {
    super(Rule.INSIDE_MIXED);
  }
}
