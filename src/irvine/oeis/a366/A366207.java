package irvine.oeis.a366;

import java.util.Arrays;
import java.util.function.BiPredicate;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001477;

/**
 * A366207 Numbers whose median of the digits is equal to 1.
 * @author Gregory Morse
 */
public class A366207 extends FilterSequence {

  /** Construct the sequence. */
  public A366207() {
    this(1);
  }

  /**
   * Select numbers with the specified digit median.
   * @param median required median
   */
  protected A366207(final int median) {
    this((n, m) -> m == 2 * median);
  }

  /**
   * Select numbers using their exact doubled digit median.
   * @param predicate tests the number and twice its digit median
   */
  protected A366207(final BiPredicate<Z, Integer> predicate) {
    super(1, new A001477(), n -> predicate.test(n, twiceMedian(n)));
  }

  private static int twiceMedian(final Z n) {
    final char[] digits = n.toString().toCharArray();
    Arrays.sort(digits);
    return digits[(digits.length - 1) / 2] + digits[digits.length / 2] - 2 * '0';
  }
}
