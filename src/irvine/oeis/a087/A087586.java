package irvine.oeis.a087;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A087586 a(1) = 1, a(n) = smallest square beginning with the digit reversal of a(n-1).
 * @author Sean A. Irvine
 */
public class A087586 extends Sequence1 {

  private Z mA = null;
  private final Z mStart;

  protected A087586(final Z start) {
    mStart = start;
  }

  /** Construct the sequence. */
  public A087586() {
    this(Z.ONE);
  }

  @Override
  public Z next() {
    if (mA == null) {
      mA = mStart;
      return mA;
    }
    final Z prefix = Functions.REVERSE.z(mA);
    final Z next = mA.add(1);
    Z power = Z.ONE;
    while (true) {
      final Z upper = prefix.add(1).multiply(power);
      Z lower = prefix.multiply(power);
      if (lower.compareTo(next) < 0) {
        lower = next;
      }
      Z root = lower.sqrt();
      // According to existing definitions only A087590 has restriction on not ending in 0
      if (root.square().compareTo(lower) < 0 || (Z.NINE.equals(mStart) && root.mod(10) == 0)) {
        root = root.add(1);
      }
      final Z square = root.square();
      if (square.compareTo(upper) < 0) {
        mA = square;
        return mA;
      }
      power = power.multiply(10);
    }
  }
}
