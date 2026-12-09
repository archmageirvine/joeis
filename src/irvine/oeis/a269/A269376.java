package irvine.oeis.a269;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.LuckySieve;

/**
 * A269376 Permutation of nonnegative integers: a(1) = 0, a(2) = 1, a(2n) = 2*a(n), a(2n+1) = 1 + 2*a(A269370(2n+1)).
 * 2*a(A269370(2n+1)).
 * @author Gregory Morse
 */
public class A269376 extends LambdaSequence {

  /** Construct the sequence. */
  public A269376() {
    this(new LuckySieve());
  }

  private A269376(final LuckySieve sieve) {
    super(1, n -> sieve.treeIndex(Z.valueOf(n), true));
  }
}
