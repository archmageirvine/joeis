package irvine.oeis.a127;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a006.A006530;
import irvine.oeis.a014.A014612;

/**
 * A127171 Difference between largest prime factors of two successive 3-almost primes.
 * @author Gregory Morse
 */
public class A127171 extends LambdaSequence {

  /** Construct the sequence. */
  public A127171() {
    this(DirectSequence.create(new A006530()), DirectSequence.forceCreate(1, new A014612()));
  }

  private A127171(final DirectSequence a006530, final DirectSequence a014612) {
    super(1, n ->
      a006530.a(a014612.a(Z.valueOf(n).add(1))).subtract(a006530.a(a014612.a(Z.valueOf(n)))));
  }
}
