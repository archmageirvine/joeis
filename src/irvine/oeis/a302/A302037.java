package irvine.oeis.a302;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.LudicSieve;

/**
 * A302037 A bigomega (A001222) analog  based on the Ludic sieve (A255127): a(1) = 0; for n &gt; 1, a(n) = 1 + a(A302032(n)).
 * a(A302032(n)).
 * @author Gregory Morse
 */
public class A302037 extends LambdaSequence {

  /** Construct the sequence. */
  public A302037() {
    this(new LudicSieve());
  }

  private A302037(final LudicSieve sieve) {
    super(1, n -> sieve.factorCount(Z.valueOf(n), false));
  }
}
