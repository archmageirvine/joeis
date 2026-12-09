package irvine.oeis.a260;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.LuckySieve;
import irvine.oeis.LudicSieve;

/**
 * A260435 Permutation mapping from Lucky sieve to Ludic sieve: a(1) = 1, for n &gt; 1: a(n) = A255127(A260438(n), A260439(n)).
 * A260439(n)).
 * @author Gregory Morse
 */
public class A260435 extends LambdaSequence {

  /** Construct the sequence. */
  public A260435() {
    this(new LuckySieve(), new LudicSieve());
  }

  private A260435(final LuckySieve sieve, final LudicSieve ludic) {
    super(1, n -> {
      final Z[] rc = sieve.shiftedPosition(Z.valueOf(n));
      return n == 1 ? Z.ONE : ludic.a(rc[0].intValueExact(), rc[1]);
    });
  }
}
