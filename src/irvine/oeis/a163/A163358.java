package irvine.oeis.a163;

import irvine.math.z.Z;
import irvine.oeis.a059.A059252;
import irvine.oeis.a059.A059253;
import irvine.oeis.transform.MultiTransformSequence;

/**
 * A163358 Inverse permutation to A163357.
 * @author Gregory Morse
 */
public class A163358 extends MultiTransformSequence {

  /** Construct the sequence. */
  public A163358() {
    this(false);
  }

  /**
   * Construct the inverse using the chosen antidiagonal order.
   * @param transpose whether to reverse the antidiagonals
   */
  protected A163358(final boolean transpose) {
    super(0, (self, n) -> {
      final Z diagonal = self.s(0).add(self.s(1));
      return diagonal.multiply(diagonal.add(1)).divide2().add(self.s(transpose ? 1 : 0));
    }, "", new A059252(), new A059253());
  }
}
