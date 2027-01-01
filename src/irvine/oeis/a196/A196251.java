package irvine.oeis.a196;

import java.util.ArrayList;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A196251 Leading terms of successive absolute differences of the partition numbers (A000041).
 * @author Gregory Morse
 */
public class A196251 extends Sequence0 {

  private final List<Z> mDiffs = new ArrayList<>();

  @Override
  public Z next() {
    Z v = Functions.PARTITIONS.z(mDiffs.size());
    for (int k = 0; k < mDiffs.size(); ++k) {
      v = v.subtract(mDiffs.set(k, v)).abs();
    }
    mDiffs.add(v);
    return v;
  }
}
