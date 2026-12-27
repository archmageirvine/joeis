package irvine.oeis.a080;

import irvine.oeis.CatalanTreeRanks;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A080320 a(n) = A057118(A080295(n)) = A080300(A080318(n)). Positions of A080318 in A014486.
 * @author Gregory Morse
 */
public class A080320 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A080320() {
    super(0, new A080318(), CatalanTreeRanks::rank);
  }
}
