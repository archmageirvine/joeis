package irvine.oeis.a238;

import irvine.oeis.PrimeSignatureFilterSequence;

/**
 * A238748 Numbers k such that each integer that appears in the prime signature of k appears an even number of times.
 * @author Gregory Morse
 */
public class A238748 extends PrimeSignatureFilterSequence {

  /** Construct the sequence. */
  public A238748() {
    super(e -> {
      for (int i = 1; i < e.length; i += 2) {
        if (e[i] != e[i - 1]) {
          return false;
        }
      }
      return (e.length & 1) == 0;
    });
  }
}
