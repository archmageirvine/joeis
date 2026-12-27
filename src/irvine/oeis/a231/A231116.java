package irvine.oeis.a231;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A231116 Numbers k such that the total number of digits of all the divisors of k written in base 2 is equal to k.
 * @author Georg Fischer, Gregory Morse
 */
public class A231116 extends FiniteSequence {

  /** Construct the sequence. */
  public A231116() {
    super(1, FINITE, new Z[0]);
    // For n >= 1024, 2*sqrt(n)*(1+log2(n)) < n.
    final int[] digits = new int[1024];
    for (int d = 1; d < digits.length; ++d) {
      for (int k = d; k < digits.length; k += d) {
        digits[k] += Integer.SIZE - Integer.numberOfLeadingZeros(d);
      }
      if (digits[d] == d) {
        add(Z.valueOf(d));
      }
    }
  }
}
