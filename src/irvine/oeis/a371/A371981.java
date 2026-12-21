package irvine.oeis.a371;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a000.A000720;
import irvine.oeis.a005.A005384;

/**
 * A371981 Number of primes between two successive Sophie Germain primes, with Sophie Germain primes not themselves included in the count.
 * @author Gregory Morse
 */
public class A371981 extends LambdaSequence {

  /** Construct the sequence. */
  public A371981() {
    this(DirectSequence.create(new A000720()), DirectSequence.forceCreate(1, new A005384()));
  }

  private A371981(final DirectSequence a000720, final DirectSequence a005384) {
    super(1, n ->
      a000720.a(a005384.a(Z.valueOf(n).add(1))).subtract(a000720.a(a005384.a(Z.valueOf(n)))).subtract(1));
  }
}
