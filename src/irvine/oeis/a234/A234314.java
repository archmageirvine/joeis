package irvine.oeis.a234;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.FilterNumberSequence;

/**
 * A234314 Let x(0)x(1)x(2)... x(q) denote the decimal expansion of n. Sequence lists the numbers n such that the suffix of decimal expansion x(1)x(2)... x(q) is the x(0)-th divisor of n.
 * @author Gregory Morse
 */
public class A234314 extends FilterNumberSequence {

  /**
   * Construct the sequence.
   * @param width number of prefix digits
   */
  protected A234314(final int width) {
    super(1, 10, n -> {
      final String s = n.toString();
      if (s.length() <= width) {
        return false;
      }
      final int k = Integer.parseInt(s.substring(0, width));
      final long suffix = Long.parseLong(s.substring(width));
      if (suffix == 0 || n % suffix != 0) {
        return false;
      }
      final Z[] d = Jaguar.factor(n).divisorsSorted();
      return k <= d.length && d[k - 1].longValue() == suffix;
    });
  }

  /** Construct the sequence. */
  public A234314() {
    this(1);
  }
}
