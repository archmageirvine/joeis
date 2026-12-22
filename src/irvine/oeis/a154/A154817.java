package irvine.oeis.a154;

import irvine.oeis.a060.A060187;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A154817 Triangle T(n,k) = A060187(n+2,k+1), 1&lt;=k&lt;=n.
 * @author Gregory Morse
 */
public class A154817 extends LambdaTriangle {

  private A154817(final A060187 triangle) {
    super(1, 1, 1, (n, k) -> triangle.a(n + 2, k + 1));
  }

  /** Construct the sequence. */
  public A154817() {
    this(new A060187());
  }
}
