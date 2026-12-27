package irvine.oeis.a104;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A104075 Repdigits, the squares of which are palindromes.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A104075 extends FiniteSequence {

  /** Construct the sequence. */
  public A104075() {
    super(0, FINITE, new Z[0]);
    add(Z.ZERO);
    // For 10 or more digits, leading and reversed trailing digits of
    // the square disagree within eight places for 1, two for 2, one otherwise.
    for (long r = 1; r < 1000000000; r = 10 * r + 1) {
      for (long n = r; n <= 9 * r; n += r) {
        if (Functions.REVERSE.l(n * n) == n * n) {
          add(Z.valueOf(n));
        }
      }
    }
  }
}
