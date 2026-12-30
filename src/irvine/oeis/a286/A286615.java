package irvine.oeis.a286;

import java.util.ArrayList;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a276.A276155;

/**
 * A286615 Square array A(n,k) = A276945(n,k)-1, read by descending antidiagonals: A(1,1), A(1,2), A(2,1), A(1,3), A(2,2), A(3,1), etc.
 * @author Gregory Morse
 */
public class A286615 extends Sequence1 {

  private final A276155 mHeads = new A276155();
  private final List<Z> mRows = new ArrayList<>();
  private int mRow = 0;

  // Shift in arbitrary precision since even short rows exceed a long.
  private Z shift(Z n) {
    Z result = Z.ZERO;
    Z place = Z.ONE;
    int j = 0;
    while (!n.isZero()) {
      final Z p = Functions.PRIME.z(++j);
      place = place.multiply(p);
      final Z[] qr = n.divideAndRemainder(p);
      result = result.add(place.multiply(qr[1]));
      n = qr[0];
    }
    return result;
  }

  @Override
  public Z next() {
    if (mRow == mRows.size()) {
      mRows.add(mHeads.next());
      mRow = 0;
    }
    final Z n = mRows.get(mRow);
    mRows.set(mRow++, shift(n));
    return n.subtract(1);
  }
}
