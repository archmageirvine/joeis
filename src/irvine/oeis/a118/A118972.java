package irvine.oeis.a118;

import java.util.ArrayList;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a000.A000957;
import irvine.oeis.triangle.LambdaTable;

/**
 * A118972 Triangle read by rows: T(n,k) is the number of hill-free Dyck paths of semilength n and having length of first descent equal to k (1&lt;=k&lt;=n; n&gt;=1). A hill in a Dyck path is a peak at level 1.
 * @author Gregory Morse
 */
public class A118972 extends LambdaTable {

  private final List<Z> mFine = new ArrayList<>();
  private final A000957 mA = new A000957();

  private Z difference(final int n) {
    while (mFine.size() <= n + 1) {
      mFine.add(mA.next());
    }
    return Functions.CATALAN.z(n).subtract(mFine.get(n + 1));
  }

  /** Construct the sequence. */
  public A118972() {
    super(1, 1, n -> new Integer[] {1, n}, null);
    mLambda = (n, k) -> k == 1
      ? difference(n).subtract(Functions.CATALAN.z(n - 1))
      : difference(n - k + 1).subtract(difference(n - k));
  }
}
