package irvine.oeis.a269;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.LuckySieve;

/**
 * A269378 Permutation of natural numbers: a(1) = 0, after which a(2n) = 1 + 2*a(n), a(2n+1) = 2 * a(A269370(n)).
 * @author Gregory Morse
 */
public class A269378 extends LambdaSequence {

  /** Construct the sequence. */
  public A269378() {
    this(new LuckySieve());
  }

  private A269378(final LuckySieve sieve) {
    super(1, n -> sieve.treeIndex(Z.valueOf(n), false));
  }
}
