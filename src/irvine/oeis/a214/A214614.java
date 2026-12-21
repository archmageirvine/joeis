package irvine.oeis.a214;

import java.util.TreeSet;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A214614 Irregular triangle read by rows: row n gives numbers &lt;= n whose Collatz trajectory contains the trajectory of n.
 * @author Gregory Morse
 */
public class A214614 extends Sequence1 {

  private final TreeSet<Z> mRow = new TreeSet<>();
  private Z mN = Z.ZERO;

  @Override
  public Z next() {
    if (mRow.isEmpty()) {
      mN = mN.add(1);
      mRow.add(Z.ONE);
      for (Z k = mN; !k.isOne(); k = Functions.COLLATZ.z(k)) {
        if (k.compareTo(mN) <= 0) {
          mRow.add(k);
        }
      }
    }
    return mRow.pollFirst();
  }
}
