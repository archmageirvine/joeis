package irvine.oeis.a302;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.LudicSieve;

/**
 * A302034 A028234 analog for a factorization process based on the Ludic sieve (A255127); Discard all instances of the (smallest) Ludic factor A272565(n) from n.
 * the (smallest) Ludic factor A272565(n) from n.
 * @author Gregory Morse
 */
public class A302034 extends LambdaSequence {

  /** Construct the sequence. */
  public A302034() {
    this(new LudicSieve());
  }

  private A302034(final LudicSieve sieve) {
    super(1, n -> sieve.discard(Z.valueOf(n), true));
  }
}
