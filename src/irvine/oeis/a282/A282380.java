package irvine.oeis.a282;

import irvine.math.function.Functions;
import irvine.oeis.a013.A013929;
import irvine.oeis.recur.SparseAdditiveCounts;
import irvine.oeis.recur.SparseSupports;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A282380 Number of ways to write n as a sum of two unordered nonsquarefree numbers.
 * @author Gregory Morse
 */
public class A282380 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A282380() {
    super(1, new SparseAdditiveCounts(1, false, SparseSupports.of(new A013929()), SparseSupports.of(new A013929())),
      (n, v) -> ((n & 1) == 0 && n > 0 && Functions.MOBIUS.i(n / 2) == 0 ? v.add(1) : v).divide2());
  }
}
