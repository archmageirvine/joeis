package irvine.oeis.a331;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a122.A122111;
import irvine.oeis.a241.A241909;

/**
 * A331596 Number of distinct prime factors of gcd(A122111(n), A241909(n)).
 * @author Gregory Morse
 */
public class A331596 extends LambdaSequence {

  /** Construct the sequence. */
  public A331596() {
    this(DirectSequence.create(new A122111()), DirectSequence.create(new A241909()));
  }

  private A331596(final DirectSequence a122111, final DirectSequence a241909) {
    super(1, n ->
      Functions.OMEGA.z(Functions.GCD.z(a122111.a(Z.valueOf(n)), a241909.a(Z.valueOf(n)))));
  }
}
