package irvine.oeis.a032;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

import java.util.TreeSet;

/**
 * A032530 The 20 primes inside the 4 X 4 matrix with all the rows, columns and major diagonals being reversible non-palindromic and distinct primes (the smallest prime-magical square): [ 1933, 1283, 9551, 3719 ].
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A032530 extends FiniteSequence {

  private static void line(final TreeSet<Z> primes, final int start, final int step) {
    int p = 0;
    for (int k = 0; k < 4; ++k) {
      p = 10 * p + "1933128395513719".charAt(start + k * step) - '0';
    }
    primes.add(Z.valueOf(p));
    primes.add(Functions.REVERSE.z(p));
  }

  private static TreeSet<Z> primes() {
    final TreeSet<Z> res = new TreeSet<>();
    for (int k = 0; k < 4; ++k) {
      line(res, 4 * k, 1);
      line(res, k, 4);
    }
    line(res, 0, 5);
    line(res, 3, 3);
    return res;
  }

  /** Construct the sequence. */
  public A032530() {
    super(1, FINITE, primes());
  }
}
