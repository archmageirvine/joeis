package irvine.oeis.a122;

import irvine.oeis.CatalanTreeIteration;
import irvine.oeis.CatalanTreeRanks;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A122231 Iterates of A122227, starting from 4.
 * @author Gregory Morse
 */
public class A122231 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A122231() {
    super(new CatalanTreeIteration(1, 4, CatalanTreeIteration.Mode.BREADTH_FIRST), CatalanTreeRanks::rank);
  }
}
