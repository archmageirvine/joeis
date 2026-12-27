package irvine.oeis.a372;

import irvine.math.z.Z;
import irvine.oeis.a000.A000079;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A372809 a(n) = number of odd digits in the decimal expansion of 2^n at positions of form x^2 + 1 (for x &gt;= 1), where position 1 corresponds to the least significant digit.
 * @author Gregory Morse
 */
public class A372809 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A372809() {
    super(0, new A000079(), n -> {
      final String s = n.toString();
      long count = 0;
      for (int k = 1; k <= (s.length() - 1) / k; ++k) {
        count += (s.charAt(s.length() - 1 - k * k) - '0') & 1;
      }
      return Z.valueOf(count);
    });
  }
}
