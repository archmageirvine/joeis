package irvine.oeis.a256;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.Sequence2;
import irvine.oeis.a005.A005187;
import irvine.oeis.a055.A055938;

/**
 * A256995 Square array A(row,col) read by antidiagonals: A(row,1) = A055938(row), and for col &gt; 1, A(row,col) = A005187(A(row,col-1)).
 * @author Gregory Morse
 */
public class A256995 extends Sequence2 {

  private final A055938 mStarts = new A055938();
  private final A005187 mStep = new A005187();
  private final List<Z> mValues = new ArrayList<>();
  private int mK;

  @Override
  public Z next() {
    if (mK == mValues.size()) {
      mValues.add(mStarts.next());
      mK = 0;
    }
    final Z v = mValues.get(mK);
    mValues.set(mK++, mStep.a(v));
    return v;
  }
}
