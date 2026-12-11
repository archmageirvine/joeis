package irvine.oeis.a265;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.a087.A087686;
import irvine.oeis.a188.A188163;
import irvine.oeis.triangle.LambdaArray;

/**
 * A265901 Square array read by descending antidiagonals: A(n,1) = A188163(n), and for k &gt; 1, A(n,k) = A087686(1+A(n,k-1)).
 * @author Gregory Morse
 */
public class A265901 extends LambdaArray {

  /** Construct the sequence. */
  public A265901() {
    this(false);
  }

  /**
   * Construct the array with optional transposition.
   * @param transpose whether to exchange the two coordinates
   */
  protected A265901(final boolean transpose) {
    this(transpose, DirectSequence.create(new A188163()), DirectSequence.create(new A087686()));
  }

  private A265901(final boolean transpose, final DirectSequence first, final DirectSequence repeats) {
    super(1, 1, 1, -1, (n, k) -> entry(first, repeats, transpose ? k : n, transpose ? n : k));
  }

  private static Z entry(final DirectSequence first, final DirectSequence repeats, final int n, final int k) {
    Z v = first.a(n);
    for (int j = 1; j < k; ++j) {
      v = repeats.a(v.add(1));
    }
    return v;
  }
}
