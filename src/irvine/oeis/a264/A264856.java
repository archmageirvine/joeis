package irvine.oeis.a264;

import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a125.A125605;

/**
 * A264856 Index of first row of triangle A125605 containing n.
 * @author Gregory Morse
 */
public class A264856 extends Sequence1 {

  private final A125605 mTriangle = new A125605();
  private final Map<Integer, Integer> mFirst = new HashMap<>();
  private int mN;
  private int mRow = -1;

  @Override
  public Z next() {
    ++mN;
    while (!mFirst.containsKey(mN)) {
      ++mRow;
      for (int k = 0; k <= mRow; ++k) {
        final Z t = mTriangle.next();
        if (t.bitLength() < Integer.SIZE && t.intValue() >= mN) {
          mFirst.putIfAbsent(t.intValue(), mRow);
        }
      }
    }
    return Z.valueOf(mFirst.remove(mN));
  }
}
