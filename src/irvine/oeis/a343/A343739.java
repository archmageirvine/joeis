package irvine.oeis.a343;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A343739 a(n) is the last digit to appear in sqrt(n) (or -1 if n is a square).
 * @author Gregory Morse
 */
public class A343739 extends Sequence1 {

  private static final Z SCALE = Z.TEN.pow(64);
  private long mN = 0;
  private final boolean mPosition;

  /**
   * Construct the sequence.
   * @param position return the position rather than the digit
   */
  protected A343739(final boolean position) {
    mPosition = position;
  }

  /** Construct the sequence. */
  public A343739() {
    this(false);
  }

  @Override
  public Z next() {
    Z n = Z.valueOf(++mN);
    if (n.isSquare()) {
      return Z.NEG_ONE;
    }
    int seen = 0;
    int pos = 0;
    while (true) {
      final String digits = n.sqrt().toString();
      while (pos < digits.length()) {
        final int d = digits.charAt(pos++) - '0';
        seen |= 1 << d;
        if (seen == 1023) {
          return Z.valueOf(mPosition ? pos : d);
        }
      }
      n = n.multiply(SCALE);
    }
  }
}
