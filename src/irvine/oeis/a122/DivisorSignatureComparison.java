package irvine.oeis.a122;

import irvine.oeis.FilterSequence;
import irvine.oeis.Sequence;

/**
 * Compare the prime exponents of ordinary and odd divisor-count minima.
 * @author Gregory Morse
 */
class DivisorSignatureComparison extends FilterSequence {

  DivisorSignatureComparison(final Sequence first, final Sequence second) {
    super(1, first, k -> !k.equals(second.next()));
  }
}
