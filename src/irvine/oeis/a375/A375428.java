package irvine.oeis.a375;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a000.A000045;

/**
 * A375428 The maximum exponent in the unique factorization of n in terms of distinct terms of A115975 using the Zeckendorf representation of the exponents in the prime factorization of n; a(1) = 0.
 * @author Gregory Morse
 */
public class A375428 extends LambdaSequence {

  /** Construct the sequence. */
  public A375428() {
    this(DirectSequence.forceCreate(0, new A000045()), DirectSequence.forceCreate(1, new A375429()));
  }

  private A375428(final DirectSequence a000045, final DirectSequence a375429) {
    super(1, n -> a000045.a(a375429.a(Z.valueOf(n))));
  }
}
