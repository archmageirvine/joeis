package irvine.oeis.a122;

import irvine.oeis.CatalanTreeRanks;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A122228 Iterates of A122227, starting from 0.
 * @author Gregory Morse
 */
public class A122228 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A122228() {
    super(new A122229(), CatalanTreeRanks::rank);
  }
}
