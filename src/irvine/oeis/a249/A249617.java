package irvine.oeis.a249;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.a198.A198380;
import irvine.oeis.a231.A231428;

/**
 * A249617 Integer partition (A194602) of the n-th set partition (A231428).
 * @author Gregory Morse
 */
public class A249617 extends A231428 {

  /** Construct the sequence. */
  public A249617() {
    super(0);
  }

  @Override
  protected Z value(final Z code, final int[] labels, final int blocks) {
    final int[] sizes = new int[blocks];
    for (final int b : labels) {
      ++sizes[b];
    }
    Arrays.sort(sizes);
    return A198380.rank(sizes);
  }
}
