package irvine.oeis.a316;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A316841 Three-column table read by rows giving integer sides of proper triangles (i,j,k) with i &gt;= j &gt;= k &gt;= 1, j+k &gt; i.
 * @author Gregory Morse
 */
public class A316841 extends Sequence1 {

  private final boolean mPrimitive;
  protected long mI = 1;
  protected long mJ = 1;
  protected long mK = 0;
  private int mColumn = 0;

  /**
   * Construct the sequence.
   * @param primitive require relatively prime sides
   */
  protected A316841(final boolean primitive) {
    mPrimitive = primitive;
  }

  /** Construct the sequence. */
  public A316841() {
    this(false);
  }

  /** Advance to the next triple in lexicographic order. */
  protected void advance() {
    do {
      if (++mK > mJ) {
        if (++mJ > mI) {
          mJ = ++mI / 2 + 1;
        }
        mK = mI - mJ + 1;
      }
    } while (mPrimitive && Functions.GCD.l(Functions.GCD.l(mI, mJ), mK) != 1);
  }

  @Override
  public Z next() {
    if (mColumn == 0) {
      advance();
    }
    final long side = mColumn == 0 ? mI : mColumn == 1 ? mJ : mK;
    mColumn = (mColumn + 1) % 3;
    return Z.valueOf(side);
  }
}
