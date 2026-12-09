package irvine.oeis.a243;

import irvine.math.z.Z;
import irvine.oeis.memory.MemorySequence;

/**
 * A243951 Self-convolution square-root of A243950, which is the sums of the squares of the q-binomial coefficients for q=2 in rows of triangle A022166.
 * for q=2 in rows of triangle A022166.
 * @author Gregory Morse
 */
public class A243951 extends MemorySequence {

  /** Construct the sequence. */
  public A243951() {
    super();
  }

  private final A243950 mSquares = new A243950();

  @Override
  protected Z computeNext() {
    Z total = mSquares.next();
    for (int k = 1; k < size(); ++k) {
      total = total.subtract(a(k).multiply(a(size() - k)));
    }
    return size() == 0 ? total : total.divide2();
  }
}
