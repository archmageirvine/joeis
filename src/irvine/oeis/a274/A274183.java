package irvine.oeis.a274;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A274183 Irregular triangular array having n-th row g(n) defined in Comments.
 * @author Gregory Morse
 */
public class A274183 extends Sequence0 {

  private final int mParity;
  private List<Z> mRow = List.of(Z.ZERO);
  private int mPos = 0;

  /** Construct the sequence. */
  public A274183() {
    this(0);
  }

  /**
   * Construct the sequence.
   * @param parity parity of entries to halve
   */
  protected A274183(final int parity) {
    mParity = parity;
  }

  @Override
  public Z next() {
    if (mPos == mRow.size()) {
      final List<Z> row = new ArrayList<>();
      for (final Z k : mRow) {
        row.add(k.add(1));
      }
      for (final Z k : mRow) {
        if (k.mod(2) == mParity) {
          row.add(k.divide2());
        }
      }
      mRow = row;
      mPos = 0;
    }
    return mRow.get(mPos++);
  }
}
