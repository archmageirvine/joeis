package irvine.oeis.a272;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.LudicSieve;

/**
 * A272565 Smallest ludic factor of n.
 * @author Gregory Morse
 */
public class A272565 extends LambdaSequence {

  /** Construct the sequence. */
  public A272565() {
    this(new LudicSieve());
  }

  private A272565(final LudicSieve sieve) {
    super(1, n -> sieve.first(Z.valueOf(n)));
  }
}
