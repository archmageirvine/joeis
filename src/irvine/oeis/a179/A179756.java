package irvine.oeis.a179;

import irvine.oeis.CatalanTreeRanks;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A179756 Iterates of A122237 starting from the initial value 8.
 * @author Gregory Morse
 */
public class A179756 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A179756() {
    super(new A179757(), CatalanTreeRanks::rank);
  }
}
