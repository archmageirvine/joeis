package irvine.oeis.a255;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.LudicSieve;

/**
 * A255128 Inverse permutation to A255127.
 * @author Gregory Morse
 */
public class A255128 extends LambdaSequence {

  /** Construct the sequence. */
  public A255128() {
    this(new LudicSieve());
  }

  private A255128(final LudicSieve sieve) {
    super(1, n -> {
      final Z[] rc = sieve.position(Z.valueOf(n));
      final Z diagonal = rc[0].add(rc[1]).subtract(1);
      return diagonal.multiply(diagonal.subtract(1)).divide2().add(rc[0]).add(1);
    });
  }
}
