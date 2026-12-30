package irvine.oeis.a329;

import irvine.oeis.CompositionLyndonCounts;
import irvine.oeis.CompositionParts;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A329131 Numbers whose prime signature is a Lyndon word.
 * @author Gregory Morse
 */
public class A329131 extends FilterSequence {

  /** Construct the sequence. */
  public A329131() {
    super(1, new A000027(), n -> CompositionLyndonCounts.length(CompositionParts.primeExponents(n), false) == 1);
  }
}
