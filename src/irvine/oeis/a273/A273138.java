package irvine.oeis.a273;

import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.Sequence;
import irvine.oeis.a269.A269526;

/**
 * A273138 Row number in which n appears for the first time in the infinite Sudoku-type array A269526.
 * @author Gregory Morse
 */
public class A273138 extends AbstractSequence {

  /** Construct the sequence. */
  public A273138() {
    super(1);
  }

  private final Sequence mA = new A269526();
  private final Map<Z, Z> mFirst = new HashMap<>();
  private Z mN = Z.ZERO;
  private long mRow = 1;
  private long mLength = 1;
  @Override
  public Z next() {
    mN = mN.add(1);
    while (!mFirst.containsKey(mN)) {
      mFirst.putIfAbsent(mA.next(), Z.valueOf(mRow));
      if (--mRow == 0) {
        mRow = ++mLength;
      }
    }
    return mFirst.remove(mN);
  }
}
