package irvine.oeis.a124;

import irvine.math.z.Z;
import irvine.oeis.CompositionPartSequence;

/**
 * A124759 Sum of products of consecutive terms for compositions in standard order.
 * @author Gregory Morse
 */
public class A124759 extends CompositionPartSequence {

  /** Construct the sequence. */
  public A124759() {
    super(0, 0, p -> {
      Z sum = Z.ZERO;
      for (int k = 1; k < p.length; ++k) {
        sum = sum.add((long) p[k - 1] * p[k]);
      }
      return sum;
    });
  }
}
