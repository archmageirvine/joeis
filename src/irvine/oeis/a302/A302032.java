package irvine.oeis.a302;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.LudicSieve;

/**
 * A302032 Discard the least ludic factor of n: a(n) = A255127(A260738(c) + r - 1, A260739(c)), where r = A260738(n), c = A260739(n) are the row and the column index of n in the table A255127; a(n) = 1 if c = 1.
 * A260738(n), c = A260739(n) are the row and the column index of n in the table A255127; a(n) = 1 if c = 1.
 * @author Gregory Morse
 */
public class A302032 extends LambdaSequence {

  /** Construct the sequence. */
  public A302032() {
    this(new LudicSieve());
  }

  private A302032(final LudicSieve sieve) {
    super(1, n -> sieve.discard(Z.valueOf(n), false));
  }
}
