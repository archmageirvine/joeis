package irvine.oeis.a173;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A173346 Numbers such that the product of numbers of 0's and 1's in the binary representation is equal to the square root of the number.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A173346 extends FiniteSequence {

  /** Construct the sequence. */
  public A173346() {
    super(1, FINITE, new Z[0]);
    // For k >= 11 bits, (k^2/4)^2 < 2^(k-1).
    for (int root = 0; root < 32; ++root) {
      final int n = root * root;
      final int ones = Integer.bitCount(n);
      final int zeros = Integer.SIZE - Integer.numberOfLeadingZeros(n) - ones;
      if (ones * zeros == root) {
        add(Z.valueOf(n));
      }
    }
  }
}
