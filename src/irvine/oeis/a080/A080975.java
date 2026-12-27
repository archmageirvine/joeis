package irvine.oeis.a080;

import irvine.oeis.CatalanTreeRanks;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A080975 A014486-index of the "Moose trees".
 * @author Gregory Morse
 */
public class A080975 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A080975() {
    super(0, new A080973(), CatalanTreeRanks::rank);
  }
}
