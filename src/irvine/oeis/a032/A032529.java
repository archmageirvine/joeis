package irvine.oeis.a032;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

import java.util.TreeSet;

/**
 * A032529 All the primes inside the record 3 X 3 matrix for the Gordon Lee problem: this is [ 113, 754, 937 ].
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A032529 extends FiniteSequence {

  private static TreeSet<Z> primes() {
    final TreeSet<Z> primes = new TreeSet<>();
    for (int row = 0; row < 3; ++row) {
      for (int col = 0; col < 3; ++col) {
        for (int dr = -1; dr <= 1; ++dr) {
          for (int dc = -1; dc <= 1; ++dc) {
            if (dr != 0 || dc != 0) {
              int p = 0;
              for (int r = row, c = col; r >= 0 && c >= 0 && r < 3 && c < 3; r += dr, c += dc) {
                p = 10 * p + "113754937".charAt(3 * r + c) - '0';
                if (Z.valueOf(p).isPrime()) {
                  primes.add(Z.valueOf(p));
                }
              }
            }
          }
        }
      }
    }
    return primes;
  }

  /** Construct the sequence. */
  public A032529() {
    super(1, FINITE, primes());
  }
}
