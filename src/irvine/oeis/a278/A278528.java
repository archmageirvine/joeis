package irvine.oeis.a278;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A278528 a(n) = number of the round in which n is removed in the Flavius sieve, 0 if it is never removed (when n is one of the terms of A000960).
 * @author Gregory Morse
 */
public class A278528 extends LambdaSequence {

  /** Construct the sequence. */
  public A278528() {
    super(1, n -> {
      final long[] pos = position(n);
      return pos[1] == 1 ? Z.ZERO : Z.valueOf(pos[0]);
    });
  }

  // Coordinates in A278505. Column 1 holds the survivors.
  static long[] position(final long n) {
    long index = n;
    for (long step = 2; step <= index; ++step) {
      if (index % step == 0) {
        return new long[] {step - 1, index / step + 1};
      }
      index -= index / step;
    }
    return new long[] {index, 1};
  }

  static Z rank(final long row, final long col) {
    return Functions.TRIANGULAR.z(row + col - 2).add(row);
  }
}
