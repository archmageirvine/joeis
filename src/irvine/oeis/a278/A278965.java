package irvine.oeis.a278;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A278965 Numbers k such that k! = 2^a * 3^b * c, where a and b are 0 or powers of 2 and c is relatively prime to 6.
 * @author Georg Fischer, Gregory Morse
 */
public class A278965 extends FiniteSequence {

  /** Construct the sequence. */
  public A278965() {
    super(1, FINITE, new Z[0]);
    // Shevelev's bound excludes k >= 20.
    int a = 0;
    int b = 0;
    for (int k = 1; k < 20; ++k) {
      a += Integer.numberOfTrailingZeros(k);
      for (int t = k; t % 3 == 0; t /= 3) {
        ++b;
      }
      if (Integer.bitCount(a) <= 1 && Integer.bitCount(b) <= 1) {
        add(Z.valueOf(k));
      }
    }
  }
}
