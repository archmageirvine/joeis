package irvine.oeis.a343;

import java.util.ArrayList;
import java.util.Collections;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A343856 Irregular table read by rows; the first row is [1]; to obtain the next row, replace each odd-indexed term u with (u, u), and each even-indexed term v with (2*v).
 * @author Gregory Morse
 */
public class A343856 extends Sequence1 {

  private ArrayList<Z> mRow = new ArrayList<>(Collections.singletonList(Z.ONE));
  private int mK = 0;

  @Override
  public Z next() {
    if (mK == mRow.size()) {
      final ArrayList<Z> row = new ArrayList<>();
      for (int k = 0; k < mK; ++k) {
        final Z t = mRow.get(k);
        if ((k & 1) == 0) {
          row.add(t);
          row.add(t);
        } else {
          row.add(t.multiply2());
        }
      }
      mRow = row;
      mK = 0;
    }
    return mRow.get(mK++);
  }
}
