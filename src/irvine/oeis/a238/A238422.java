package irvine.oeis.a238;

import irvine.oeis.recur.NeighborRestrictedCompositions;

/**
 * A238422 Number of compositions of n where no consecutive parts differ by 1.
 * @author Gregory Morse
 */
public class A238422 extends NeighborRestrictedCompositions {

  /** Construct the sequence. */
  public A238422() {
    super(Rule.NOT_ONE);
  }
}
