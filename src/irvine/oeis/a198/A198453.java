package irvine.oeis.a198;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A198453 Consider triples a&lt;=b&lt;c where (a^2+b^2-c^2)/(c-a-b) = 1, ordered by a and then b; sequence gives a, b and c values in that order.
 * @author Gregory Morse
 */
public class A198453 extends Sequence1 {

  private final int mK;
  private final int mColumn;
  private final Z[] mTriple = new Z[3];
  private int mPos = 3;
  private long mA = 1;
  private long mD;

  // Column 0 gives the entire triple, columns 1 to 3 select a, b or c.
  protected A198453(final int k, final int column) {
    mK = k;
    mColumn = column;
  }

  /** Construct the sequence. */
  public A198453() {
    this(1, 0);
  }

  @Override
  public Z next() {
    if (mPos < 3) {
      return mTriple[mPos++];
    }
    // With d = c - b, a(a+k) = d(2b+d+k). Decreasing d increases b.
    while (true) {
      if (--mD <= 0) {
        mD = mA++;
      }
      final Z[] qr = Z.valueOf(mA).multiply(mA + mK).divideAndRemainder(Z.valueOf(mD));
      if (qr[1].isZero()) {
        final Z twice = qr[0].subtract(mD + mK);
        if (twice.isEven() && twice.divide2().compareTo(Z.valueOf(mA)) >= 0) {
          mTriple[0] = Z.valueOf(mA);
          mTriple[1] = twice.divide2();
          mTriple[2] = mTriple[1].add(mD);
          if (mColumn != 0) {
            return mTriple[mColumn - 1];
          }
          mPos = 1;
          return mTriple[0];
        }
      }
    }
  }
}
