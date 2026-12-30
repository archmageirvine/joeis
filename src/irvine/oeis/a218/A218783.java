package irvine.oeis.a218;

import irvine.oeis.CatalanTreeRanks;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A218783 A014486-indices for the compact representation of Beanstalk-tree, with the lesser numbers coming to the right hand side.
 * @author Gregory Morse
 */
public class A218783 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A218783() {
    super(1, new A218782(), CatalanTreeRanks::rank);
  }
}
