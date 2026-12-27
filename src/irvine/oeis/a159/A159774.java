package irvine.oeis.a159;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.a147.A147514;

/**
 * A159774 Least number m, written in base n, such that m/2 is obtained merely by shifting the leftmost digit of m to the right end, and 2m by shifting the rightmost digit of m to the left end, digits defined in base n.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A159774 extends FiniteSequence {

  /** Construct the sequence. */
  public A159774() {
    super(3, FINITE, new Z[0]);
    final A147514 seq = new A147514();
    for (int base = 3; ; ++base) {
      final String digits = seq.next().toString(base);
      if (digits.chars().anyMatch(c -> c > '9')) {
        return;
      }
      add(new Z(digits));
    }
  }
}
