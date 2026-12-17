package irvine.oeis.a195;

import java.util.TreeSet;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A195374 Perfect cubes in which each digit is a prime number.
 * @author Georg Fischer
 */
public class A195374 extends FiniteSequence {

  private static final int DIGITS = (1 << 2) | (1 << 3) | (1 << 5) | (1 << 7);

  // Extending the root on the left preserves all previously tested low digits of the cube.
  private static void search(final TreeSet<Z> terms, final long suffix, final long place) {
    for (int d = 0; d < 10; ++d) {
      final long n = suffix + d * place;
      final Z cube = Z.valueOf(n).pow(3);
      final int digit = (int) cube.divide(place).mod(10L);
      if ((DIGITS & (1 << digit)) != 0) {
        if (d != 0 && (Functions.SYNDROME.i(cube) & ~DIGITS) == 0) {
          terms.add(cube);
        }
        if (place < 1000000000L) {
          search(terms, n, 10 * place);
        }
      }
    }
  }

  private static TreeSet<Z> cubes() {
    final TreeSet<Z> terms = new TreeSet<>();
    search(terms, 0, 1);
    return terms;
  }

  /** Construct the sequence. */
  public A195374() {
    // Known prefix only: search roots of at most ten digits.
    super(1, BRIEF, cubes());
  }
}
