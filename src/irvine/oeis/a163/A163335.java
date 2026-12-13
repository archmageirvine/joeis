package irvine.oeis.a163;

import irvine.math.z.Z;
import irvine.oeis.transform.MultiTransformSequence;

/**
 * A163335 Inverse permutation to A163334.
 * @author Gregory Morse
 */
public class A163335 extends MultiTransformSequence {

  /** Construct the sequence. */
  public A163335() {
    this(false);
  }

  /**
   * Construct the inverse using the chosen antidiagonal order.
   * @param transpose whether to reverse the antidiagonals
   */
  protected A163335(final boolean transpose) {
    super(0, (self, n) -> {
      final Z diagonal = self.s(0).add(self.s(1));
      return diagonal.multiply(diagonal.add(1)).divide2().add(self.s(transpose ? 0 : 1));
    }, "", new A163528(), new A163529());
  }
}
