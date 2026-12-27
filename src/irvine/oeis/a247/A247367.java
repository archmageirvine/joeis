package irvine.oeis.a247;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.recur.SparseAdditiveCounts;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A247367 Number of ways to write n as a sum of a square and a nonsquare.
 * @author Gregory Morse
 */
public class A247367 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A247367() {
    super(0, new SparseAdditiveCounts(0, false, k -> (long) k * k, k -> (long) k * k),
      (n, v) -> Z.valueOf(Functions.SQRT.i(n) + 1).subtract(v));
  }
}
