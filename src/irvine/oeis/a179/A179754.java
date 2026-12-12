package irvine.oeis.a179;

import irvine.oeis.CatalanTreeRanks;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A179754 Iterates of A122237 starting from the initial value 6.
 * @author Gregory Morse
 */
public class A179754 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A179754() {
    super(new A179755(), CatalanTreeRanks::rank);
  }
}
