package irvine.oeis.a174;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A174039 A triangle sequence of the form:q=2:t(n,m,q)=Sum[q^i*Floor[Eulerian[n + 1, m]/2^i], {i, 0, 10}].
 * @author Gregory Morse
 */
public class A174039 extends LambdaTriangle {

  /**
   * Construct the triangle.
   * @param q weight base
   */
  protected A174039(final int q) {
    super(0, (n, k) -> {
      final Z e = Functions.EULERIAN1.z(n + 1, k);
      Z sum = Z.ZERO;
      for (int i = 10; i >= 0; --i) {
        sum = sum.multiply(q).add(e.shiftRight(i));
      }
      return sum;
    });
  }

  /** Construct the sequence. */
  public A174039() {
    this(2);
  }
}
