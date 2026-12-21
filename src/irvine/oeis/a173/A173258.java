package irvine.oeis.a173;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A173258 Number of compositions of n where differences between neighboring parts are in {-1,1}.
 * @author Gregory Morse
 */
public class A173258 extends Sequence0 {

  private final List<Z[]> mEnds = new ArrayList<>();

  private Z ending(final int weight, final int part) {
    if (part < 1 || part > weight) {
      return Z.ZERO;
    }
    final Z[] row = mEnds.get(part);
    return row[weight % row.length];
  }

  @Override
  public Z next() {
    final int n = mEnds.size();
    // A word ending at j can next gain weight j-1 or j+1. Keep only
    // this window of counts for each possible last part.
    mEnds.add(new Z[n + 2]);
    Z sum = Z.ONE; // the singleton, or the empty composition at zero
    for (int j = 1; j <= n; ++j) {
      final Z[] row = mEnds.get(j);
      if (j == n) {
        row[n] = Z.ONE;
      } else {
        final Z count = ending(n - j, j - 1).add(ending(n - j, j + 1));
        row[n % row.length] = count;
        sum = sum.add(count);
      }
    }
    return sum;
  }
}
