package irvine.oeis.a271;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.LudicSieve;

/**
 * A271420 Nonludicity of n.
 * @author Gregory Morse
 */
public class A271420 extends LambdaSequence {

  /** Construct the sequence. */
  public A271420() {
    this(new LudicSieve());
  }

  private A271420(final LudicSieve sieve) {
    super(1, n -> {
      final Z[] rc = sieve.position(Z.valueOf(n));
      return rc[1].isOne() ? Z.ZERO : rc[0];
    });
  }
}
