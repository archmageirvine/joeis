package irvine.oeis.a175;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.FilterNumberSequence;

/**
 * A175522 A000120-perfect numbers.
 * @author Gregory Morse
 */
public class A175522 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A175522() {
    super(1, 1, n -> {
      int remaining = 2 * Long.bitCount(n);
      for (final Z d : Jaguar.factor(n).divisors()) {
        remaining -= d.bitCount();
        if (remaining < 0) {
          return false;
        }
      }
      return remaining == 0;
    });
  }
}
