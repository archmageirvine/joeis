package irvine.oeis.a122;

import irvine.oeis.CatalanTreeIteration;
import irvine.oeis.CatalanTreeRanks;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A122234 Iterates of A122227, starting from 5.
 * @author Gregory Morse
 */
public class A122234 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A122234() {
    super(new CatalanTreeIteration(1, 5, CatalanTreeIteration.Mode.BREADTH_FIRST), CatalanTreeRanks::rank);
  }
}
