package irvine.oeis.a218;

import irvine.math.function.Functions;
import irvine.oeis.DirectSequence;
import irvine.oeis.a093.A093883;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A218566 Triangle T[r,c]=(r-1)*binomial(r-1,c-1)*(c-1)!*A093883(c), read by rows.
 * @author Gregory Morse
 */
public class A218566 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A218566() {
    this(DirectSequence.create(new A093883()));
  }

  private A218566(final DirectSequence seq) {
    super(1, 1, 1, (n, k) -> Functions.FALLING_FACTORIAL.z(n - 1, k - 1).multiply(n - 1).multiply(seq.a(k)));
  }
}
