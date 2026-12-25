package irvine.oeis.a333;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;
import irvine.oeis.transform.PrimorialDigits;

/**
 * A333427 Numbers k such that k and k+1 are both primorial base Niven numbers (A333426).
 * @author Gregory Morse
 */
public class A333427 extends FilterSequence {

  /** Construct the sequence. */
  public A333427() {
    super(1, new A000027(), n -> qualifies(n, 2));
  }

  private static boolean qualifies(final Z n, final int length) {
    for (int j = 0; j < length; ++j) {
      final Z value = n.add(j);
      if (value.mod(PrimorialDigits.sum(value)) != 0) {
        return false;
      }
    }
    return true;
  }
}
