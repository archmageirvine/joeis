package irvine.oeis.a342;

import irvine.oeis.recur.NeighborRestrictedCompositions;

/**
 * A342330 Number of compositions of n with all adjacent parts (x,y) satisfying x &lt; 2y and y &lt; 2x.
 * @author Gregory Morse
 */
public class A342330 extends NeighborRestrictedCompositions {

  /** Construct the sequence. */
  public A342330() {
    super(Rule.INSIDE_STRICT);
  }
}
