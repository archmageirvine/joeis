package irvine.oeis.a177;

import irvine.oeis.PrimeSignatureFilterSequence;

/**
 * A177880 Numbers k such that not all exponents in the prime power factorization of k are in A005836.
 * @author Gregory Morse
 */
public class A177880 extends PrimeSignatureFilterSequence {

  /** Construct the sequence. */
  public A177880() {
    super(e -> {
      for (final int k : e) {
        for (int j = k; j > 0; j /= 3) {
          if (j % 3 == 2) {
            return true;
          }
        }
      }
      return false;
    });
  }
}
