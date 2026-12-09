package irvine.oeis.a260;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.LuckySieve;
import irvine.oeis.LudicSieve;

/**
 * A260436 Permutation mapping from Ludic sieve to Lucky sieve: a(1) = 1, for n &gt; 1: a(n) = A255551(A260738(n), A260739(n)).
 * A260739(n)).
 * @author Gregory Morse
 */
public class A260436 extends LambdaSequence {

  /** Construct the sequence. */
  public A260436() {
    this(new LuckySieve(), new LudicSieve());
  }

  private A260436(final LuckySieve sieve, final LudicSieve ludic) {
    super(1, n -> {
      final Z[] rc = ludic.position(Z.valueOf(n));
      return n == 1 ? Z.ONE : sieve.shiftedEntry(rc[0].intValueExact(), rc[1]);
    });
  }
}
