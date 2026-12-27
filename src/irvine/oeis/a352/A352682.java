package irvine.oeis.a352;

import irvine.oeis.triangle.LambdaTriangle;

/**
 * A352682 Array read by ascending antidiagonals. A(n, k) = (n-1)*Gould(k-1) + Bell(k) for n &gt;= 0 and k &gt;= 1, A(n, 0) = 1.
 * @author Gregory Morse
 */
public class A352682 extends LambdaTriangle {

  private A352682(final A352685 triangle) {
    // First column of each Aitken triangle.
    super(0, (n, k) -> {
      final long t = (long) k * (k + 1) / 2;
      return triangle.a(t + n - k, t);
    });
  }

  /** Construct the sequence. */
  public A352682() {
    this(new A352685());
  }
}
