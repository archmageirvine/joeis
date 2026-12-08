package irvine.oeis.a255;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.LuckySieve;

/**
 * A255552 Inverse permutation to A255551.
 * @author Gregory Morse
 */
public class A255552 extends LambdaSequence {

  /** Construct the sequence. */
  public A255552() {
    this(new LuckySieve());
  }

  private A255552(final LuckySieve sieve) {
    super(1, n -> {
      final Z[] rc = sieve.shiftedPosition(Z.valueOf(n));
      return n == 1 ? Z.ONE : LuckySieve.index(2, rc[0], rc[1]);
    });
  }
}
