package irvine.oeis.a218;

import irvine.oeis.CatalanTreeRanks;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A218781 A014486-indices for the compact representation of Beanstalk-tree, with the lesser numbers coming to the left hand side.
 * @author Gregory Morse
 */
public class A218781 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A218781() {
    super(1, new A218780(), CatalanTreeRanks::rank);
  }
}
