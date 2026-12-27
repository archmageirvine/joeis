package irvine.oeis.a018;

import java.util.function.BiPredicate;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.a002.A002376;

/**
 * A018888 Numbers which are not the sum of seven nonnegative cubes.
 * @author Sean A. Irvine
 * @author Gregory Morse
 */
public class A018888 extends FiniteSequence {

  /**
   * Construct the sequence.
   * @param accept condition on the number and its minimum number of cubes
   */
  protected A018888(final BiPredicate<Integer, Integer> accept) {
    super(1, FINITE, new Z[0]);
    final A002376 cubes = new A002376();
    // By Siksek, every larger number is a sum of seven nonnegative cubes.
    for (int n = 1; n <= 454; ++n) {
      if (accept.test(n, cubes.next().intValueExact())) {
        add(Z.valueOf(n));
      }
    }
  }

  /** Construct the sequence. */
  public A018888() {
    this((n, k) -> k > 7);
  }
}
