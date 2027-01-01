package irvine.oeis.a253;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A253248 Number of k &lt;= n with A000203(k) &lt;= A000203(n).
 * @author Gregory Morse
 */
public class A253248 extends Sequence1 {

  private final List<Z> mValues = new ArrayList<>();

  @Override
  public Z next() {
    final Z s = Functions.SIGMA1.z(mValues.size() + 1);
    int pos = Collections.binarySearch(mValues, s);
    if (pos < 0) {
      pos = -pos - 1;
    } else {
      while (pos < mValues.size() && mValues.get(pos).equals(s)) {
        ++pos;
      }
    }
    mValues.add(pos, s);
    return Z.valueOf(pos + 1);
  }
}
