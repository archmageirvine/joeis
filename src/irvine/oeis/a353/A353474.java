package irvine.oeis.a353;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a052.A052126;
import irvine.oeis.a143.A143731;
import irvine.oeis.a302.A302048;

/**
 * A353474 a(n) = 1 if n is a number of the form p^2 * q, where p and q are primes with p &lt; q, otherwise 0.
 * @author Gregory Morse
 */
public class A353474 extends LambdaSequence {

  /** Construct the sequence. */
  public A353474() {
    this(DirectSequence.forceCreate(1, new A052126()), DirectSequence.forceCreate(1, new A143731()), DirectSequence.forceCreate(0, new A302048()));
  }

  private A353474(final DirectSequence a052126, final DirectSequence a143731, final DirectSequence a302048) {
    super(1, n -> a143731.a(Z.valueOf(n)).multiply(a302048.a(a052126.a(Z.valueOf(n)))));
  }
}
