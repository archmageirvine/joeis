package irvine.oeis.a122;

import irvine.oeis.CatalanTreeIteration;
import irvine.oeis.CatalanTreeRanks;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A122238 Iterates of A122227, starting from 7.
 * @author Gregory Morse
 */
public class A122238 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A122238() {
    super(new CatalanTreeIteration(1, 7, CatalanTreeIteration.Mode.BREADTH_FIRST), CatalanTreeRanks::rank);
  }
}
