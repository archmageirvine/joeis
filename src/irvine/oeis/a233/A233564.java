package irvine.oeis.a233;

import irvine.oeis.CompositionParts;
import irvine.oeis.CompositionRankFilter;

/**
 * A233564 c-squarefree numbers: positive integers which in binary are concatenation of distinct parts of the form 10...0 with nonnegative number of zeros.
 * @author Gregory Morse
 */
public class A233564 extends CompositionRankFilter {

  /** Construct the sequence. */
  public A233564() {
    super(1, CompositionParts::allDistinct);
  }
}
