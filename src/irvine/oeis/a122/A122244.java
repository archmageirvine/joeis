package irvine.oeis.a122;

import irvine.oeis.CatalanTreeRanks;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A122244 Iterates of A122237, starting from 5.
 * @author Gregory Morse
 */
public class A122244 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A122244() {
    super(new A122245(), CatalanTreeRanks::rank);
  }
}
