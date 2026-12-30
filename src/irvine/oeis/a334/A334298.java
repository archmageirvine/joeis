package irvine.oeis.a334;

import irvine.oeis.CompositionLyndonCounts;
import irvine.oeis.CompositionParts;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A334298 Numbers whose prime signature is a reversed Lyndon word.
 * @author Gregory Morse
 */
public class A334298 extends FilterSequence {

  /** Construct the sequence. */
  public A334298() {
    super(1, new A000027(), n -> CompositionLyndonCounts.length(CompositionParts.reverse(CompositionParts.primeExponents(n)), false) <= 1);
  }
}
