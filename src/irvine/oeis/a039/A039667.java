package irvine.oeis.a039;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A039667 Numbers k that together with their double and triple contain every digit from 1-9 exactly once.
 * @author Georg Fischer, Gregory Morse
 */
public class A039667 extends FiniteSequence {

  protected A039667(final int multiples) {
    super(0, FINITE, new Z[0]);
    for (int n = 1; ; ++n) {
      final StringBuilder digits = new StringBuilder();
      for (int m = 1; m <= multiples; ++m) {
        digits.append(m * n);
      }
      if (digits.length() > 9) {
        break;
      }
      if (digits.length() == 9) {
        final char[] chars = digits.toString().toCharArray();
        Arrays.sort(chars);
        if ("123456789".equals(new String(chars))) {
          add(Z.valueOf(n));
        }
      }
    }
  }

  /** Construct the sequence. */
  public A039667() {
    this(3);
  }
}
