package irvine.oeis.a276;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.LudicSieve;

/**
 * A276570 a(n) = n modulo ludic factor of n: n mod A272565(n).
 * @author Gregory Morse
 */
public class A276570 extends LambdaSequence {

  /** Construct the sequence. */
  public A276570() {
    this(new LudicSieve());
  }

  private A276570(final LudicSieve sieve) {
    super(1, n -> Z.valueOf(n).mod(sieve.first(Z.valueOf(n))));
  }
}
