package irvine.oeis.a374;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001477;

/**
 * A374664 Nonnegative numbers whose binary expansion has no ones in common with some of its cyclic shifts.
 * @author Gregory Morse
 */
public class A374664 extends FilterSequence {

  private static boolean is(final Z n) {
    Z t = n;
    do {
      if (n.and(t).isZero()) {
        return true;
      }
      t = t.isOdd() ? t.shiftRight(1).setBit(n.bitLength() - 1) : t.shiftRight(1);
    } while (!t.equals(n));
    return false;
  }

  /** Construct the sequence. */
  public A374664() {
    super(1, new A001477(), A374664::is);
  }
}
