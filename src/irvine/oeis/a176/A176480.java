package irvine.oeis.a176;

import irvine.oeis.DirectSequence;
import irvine.oeis.recur.LinearRecurrence;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A176480 Triangle: let b(n) = 3*b(n - 1) - 2*b(n - 2) + b(n - 3), then T(n,m) = b(n) - b(m) - b(n - m) + 1.
 * @author Gregory Morse
 */
public class A176480 extends LambdaTriangle {

  /**
   * Construct the triangle from a recurrence for the auxiliary sequence.
   * @param recurrence coefficients in increasing order
   * @param initial initial terms
   */
  protected A176480(final long[] recurrence, final long[] initial) {
    this(DirectSequence.forceCreate(0, new LinearRecurrence(0, recurrence, initial)));
  }

  private A176480(final DirectSequence b) {
    super(0, (n, k) -> b.a(n).subtract(b.a(k)).subtract(b.a(n - k)).add(1));
  }

  /** Construct the sequence. */
  public A176480() {
    this(new long[] {1, -2, 3}, new long[] {0, 1, 3});
  }
}
