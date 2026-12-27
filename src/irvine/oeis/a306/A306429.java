package irvine.oeis.a306;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A306429 According to Larry Baggett, this sequence appeared on a Florida College Prep Exam. The exam question was, of course, given six or seven terms, to find the next term.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A306429 extends FiniteSequence {

  /** Construct the sequence. */
  public A306429() {
    super(1, FINITE, new int[0]);
    // Bernard Schott's rule: multiply, divide, add until the divisor would be zero.
    int n = 6;
    add(Z.valueOf(n));
    for (int k = 7; k > 0; --k) {
      if (k % 3 == 1) {
        n *= k;
      } else if (k % 3 == 0) {
        n /= k;
      } else {
        n += k;
      }
      add(Z.valueOf(n));
    }
  }
}
