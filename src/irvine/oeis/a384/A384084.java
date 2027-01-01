package irvine.oeis.a384;

import irvine.oeis.PrimeSignatureFilterSequence;

/**
 * A384084 Numbers whose prime signatures are self-conjugate.
 * @author Gregory Morse
 */
public class A384084 extends PrimeSignatureFilterSequence {

  /** Construct the sequence. */
  public A384084() {
    super(e -> {
      int j = e.length;
      for (int i = 0; i < e.length; ++i) {
        while (j > 0 && e[j - 1] <= i) {
          --j;
        }
        if (e[i] != j) {
          return false;
        }
      }
      return true;
    });
  }
}
