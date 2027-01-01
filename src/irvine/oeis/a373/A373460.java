package irvine.oeis.a373;

import irvine.oeis.a000.A000027;
import irvine.oeis.transform.AdjacentFilterSequence;

/**
 * A373460 Numbers k such that k and k+1 both have an equal number of even and odd digits.
 * @author Gregory Morse
 */
public class A373460 extends AdjacentFilterSequence {

  /** Construct the sequence. */
  public A373460() {
    super(1, new A000027(), n -> {
      int balance = 0;
      for (final char c : n.toString().toCharArray()) {
        balance += (c & 1) == 0 ? 1 : -1;
      }
      return balance == 0;
    });
  }
}
