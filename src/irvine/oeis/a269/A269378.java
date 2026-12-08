package irvine.oeis.a269;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.LuckySieve;

/**
 * A269378 Inverse permutation to A269377.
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
