package irvine.oeis.a228;

import irvine.math.z.Z;
import irvine.oeis.WordRunCounts;
import irvine.oeis.triangle.Triangle;

/**
 * A228617
 * @author Gregory Morse
 */
public class A228617 extends Triangle {


  /** Construct the sequence. */
  public A228617() {
    super(0, 1);
  }

  @Override
  protected Z compute(final int n, final int k) {
    return k == 0 ? (n == 0 ? Z.ONE : Z.ZERO) : WordRunCounts.minimum(n, k).subtract(WordRunCounts.minimum(n, k + 1));
  }
}
