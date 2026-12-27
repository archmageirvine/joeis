package irvine.oeis.a326;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.a000.A000364;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A326724 Triangle with Euler (secant) numbers, read by rows, T(n, k) for 0 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A326724 extends LambdaTriangle {

  private A326724(final DirectSequence secant) {
    super(0, (n, k) -> {
      final Z t = secant.a(n).multiply(Binomial.binomial(n, k));
      return ((n - k) & 1) == 0 ? t : t.negate();
    });
  }

  /** Construct the sequence. */
  public A326724() {
    this(DirectSequence.forceCreate(0, new A000364()));
  }
}
