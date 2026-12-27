package irvine.oeis.a226;

import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A226030 Smallest m such that A226029(m) = n.
 * @author Gregory Morse
 */
public class A226030 extends Sequence1 {

  private final Map<Z, Z> mFirst = new HashMap<>();
  private Z mN = Z.ZERO;
  private Z mBoundary = Z.TEN;
  private long mDigits = 1;

  /** Construct the sequence. */
  public A226030() {
    mFirst.put(Z.ONE, Z.ONE);
  }

  private void advance() {
    // Row j is the first row with a number having mDigits+1 decimal digits.
    Z j = mBoundary.shiftLeft(3).add(1).sqrt().subtract(1).divide2();
    Z end = j.multiply(j.add(1)).divide2();
    if (end.compareTo(mBoundary) < 0) {
      j = j.add(1);
      end = end.add(j);
    }
    final Z r = end.subtract(mBoundary).add(1);
    // There are r longer numbers in row j; adjacent rows have uniform lengths.
    mFirst.putIfAbsent(r.add(mDigits), j.subtract(1));
    mFirst.putIfAbsent(j.subtract(r).add(mDigits + 1), j);
    mFirst.putIfAbsent(Z.valueOf(++mDigits), j.add(1));
    mBoundary = mBoundary.multiply(10);
  }

  @Override
  public Z next() {
    mN = mN.add(1);
    Z index;
    while ((index = mFirst.remove(mN)) == null) {
      advance();
    }
    return index;
  }
}
