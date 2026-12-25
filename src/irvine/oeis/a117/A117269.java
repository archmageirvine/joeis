package irvine.oeis.a117;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.a052.A052886;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A117269 Triangle T, read by rows, that satisfies matrix equation: T - (T-I)^2 = C, where C is Pascal's triangle.
 * @author Gregory Morse
 */
public class A117269 extends LambdaTriangle {

  /** Construct the sequence. */
  public A117269() {
    this(new A052886());
  }

  private A117269(final A052886 column) {
    super(0, (n, k) -> n.equals(k) ? Z.ONE : Binomial.binomial(n, k).multiply(column.a(n - k)));
  }
}
