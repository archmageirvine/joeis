package irvine.oeis.a218;

import irvine.oeis.CatalanTreeRanks;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A218779 A014486-indices for the Beanstalk-tree growing one natural number at time, starting from the tree of one internal node (1), with the "lesser numbers to the right hand side" construction.
 * @author Gregory Morse
 */
public class A218779 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A218779() {
    super(1, new A218778(), CatalanTreeRanks::rank);
  }
}
