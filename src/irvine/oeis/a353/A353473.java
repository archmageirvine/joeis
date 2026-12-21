package irvine.oeis.a353;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a032.A032742;
import irvine.oeis.a143.A143731;
import irvine.oeis.a302.A302048;

/**
 * A353473 a(n) = 1 if n is a number of the form p * q^2, where p and q are primes with p &lt; q, otherwise 0.
 * @author Gregory Morse
 */
public class A353473 extends LambdaSequence {

  /** Construct the sequence. */
  public A353473() {
    this(DirectSequence.create(new A032742()), DirectSequence.forceCreate(1, new A143731()), DirectSequence.forceCreate(0, new A302048()));
  }

  private A353473(final DirectSequence a032742, final DirectSequence a143731, final DirectSequence a302048) {
    super(1, n -> a143731.a(Z.valueOf(n)).multiply(a302048.a(a032742.a(Z.valueOf(n)))));
  }
}
