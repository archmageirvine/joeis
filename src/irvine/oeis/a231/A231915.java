package irvine.oeis.a231;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.SeparatedFiberCounts;
import irvine.oeis.triangle.CompletedRowTriangle;
import java.util.ArrayList;
import java.util.List;

/**
 * A231915 Number T(n,k) of endofunctions on [n] such that at most k elements with nonempty preimage have equal preimage cardinality and non-equinumerous preimages have cardinalities that differ by at least k; triangle T(n,k), n&gt;=0, 0&lt;=k&lt;=n, read by rows.
 * @author Gregory Morse
 */
public class A231915 extends CompletedRowTriangle {

  private final List<SeparatedFiberCounts> mCounters = new ArrayList<>();
  private final DirectSequence mEqualSizes = new A231812();

  @Override
  protected Z[] computeRow(final int n) {
    final Z[] row = new Z[n + 1];
    while (mCounters.size() < n - 1) {
      mCounters.add(new SeparatedFiberCounts(mCounters.size()));
    }
    for (int k = 0; k < n - 1; ++k) {
      row[k] = mCounters.get(k).a(n);
    }
    row[n] = mEqualSizes.a(n);
    if (n > 0) {
      row[n - 1] = row[n].subtract(Functions.FACTORIAL.z(n));
    }
    return row;
  }

  /** Construct the sequence. */
  public A231915() {
    super();
  }
}
