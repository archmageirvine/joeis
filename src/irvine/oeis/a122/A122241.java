package irvine.oeis.a122;

import irvine.oeis.CatalanTreeRanks;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A122241 Iterates of A122237, starting from 4.
 * @author Gregory Morse
 */
public class A122241 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A122241() {
    super(new A122242(), CatalanTreeRanks::rank);
  }
}
