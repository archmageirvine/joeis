package irvine.oeis.a080;

import irvine.oeis.CatalanTreeRanks;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A080270 Positions of A080268 in A014486.
 * @author Gregory Morse
 */
public class A080270 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A080270() {
    super(0, new A080268(), CatalanTreeRanks::rank);
  }
}
