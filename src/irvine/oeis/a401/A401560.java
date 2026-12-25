package irvine.oeis.a401;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a010.A010052;
import irvine.oeis.a206.A206369;

/**
 * A401560 Sum of the numbers k in [1..n] such that gcd(n,k) is not a square.
 * @author Gregory Morse
 */
public class A401560 extends LambdaSequence {

  /** Construct the sequence. */
  public A401560() {
    this(DirectSequence.create(new A010052()), DirectSequence.create(new A206369()));
  }

  private A401560(final DirectSequence s0, final DirectSequence s1) {
    super(1, n -> Z.valueOf(n).add(1).subtract(s0.a(n)).subtract(s1.a(n)).multiply(Z.valueOf(n)).divide(2));
  }
}
