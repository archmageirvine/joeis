package irvine.oeis.a099;

import irvine.math.cr.CR;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A099969 Write 1/e as a binary fraction; read this from left to right and whenever a 1 appears, note the integer formed by reading leftwards from that 1.
 * @author Gregory Morse
 */
public class A099969 extends Sequence0 {

  private final CR mX;
  private int mN = 0;
  private Z mReverse = Z.ZERO;

  protected A099969(final CR x) {
    mX = x;
  }

  /** Construct the sequence. */
  public A099969() {
    this(CR.E.inverse());
  }

  private boolean bit(final int n) {
    // Refine until both bounds give the same binary prefix.
    for (int guard = 16; ; guard *= 2) {
      final Z approx = mX.getApprox(-n - guard);
      final Z lower = approx.subtract(1).shiftRight(guard);
      if (lower.equals(approx.add(1).shiftRight(guard))) {
        return lower.isOdd();
      }
    }
  }

  @Override
  public Z next() {
    while (!bit(++mN)) {
      // Only emit a prefix when the next bit is one.
    }
    mReverse = mReverse.setBit(mN - 1);
    return mReverse;
  }
}
