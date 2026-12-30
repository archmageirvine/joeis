package irvine.oeis.a080;

import irvine.oeis.CatalanTreeRanks;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A080312 Positions of A080313 in A014486.
 * @author Gregory Morse
 */
public class A080312 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A080312() {
    super(0, new A080313(), CatalanTreeRanks::rank);
  }
}
