package irvine.oeis.a107;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a000.A000040;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A107740 Number of numbers m such that prime(n) = m + (digit sum of m).
 * @author Gregory Morse
 */
public class A107740 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A107740() {
    super(1, new A000040(), p -> {
      long count = 0;
      for (int k = 1; k <= 9 * p.toString().length() && p.compareTo(k) > 0; ++k) {
        if (Functions.DIGIT_SUM.i(p.subtract(k)) == k) {
          ++count;
        }
      }
      return Z.valueOf(count);
    });
  }
}
