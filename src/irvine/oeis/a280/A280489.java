package irvine.oeis.a280;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a241.A241909;

/**
 * A280489 a(n) = gcd(n,A241909(n)).
 * @author Gregory Morse
 */
public class A280489 extends LambdaSequence {

  /** Construct the sequence. */
  public A280489() {
    this(DirectSequence.create(new A241909()));
  }

  private A280489(final DirectSequence a241909) {
    super(1, n -> Functions.GCD.z(Z.valueOf(n), a241909.a(Z.valueOf(n))));
  }
}
