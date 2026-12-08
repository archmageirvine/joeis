package irvine.oeis.a255;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.LuckySieve;

/**
 * A255546 Inverse permutation to A255545.
 * @author Gregory Morse
 */
public class A255546 extends LambdaSequence {

  /** Construct the sequence. */
  public A255546() {
    this(new LuckySieve());
  }

  private A255546(final LuckySieve sieve) {
    super(1, n -> {
      final Z[] rc = sieve.locate(Z.valueOf(n));
      return LuckySieve.index(1, rc[0], rc[1].add(1));
    });
  }
}
