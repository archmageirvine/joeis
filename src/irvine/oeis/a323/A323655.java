package irvine.oeis.a323;

import irvine.math.z.Z;
import irvine.oeis.Combiner;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.EulerTransform;

/**
 * A323655 Number of non-isomorphic multiset partitions of weight n with at most 2 distinct vertices, or with at most 2 (not necessarily distinct) edges.
 * @author Gregory Morse
 */
public class A323655 extends Combiner {

  /** Construct the sequence. */
  public A323655() {
    super(0,
      new EulerTransform(0, new LambdaSequence(1, k -> Z.valueOf(k + 1)), 1L),
      new EulerTransform(0, new LambdaSequence(1, k -> (k & 1) == 0 ? Z.valueOf((k + 6) / 4) : Z.ZERO), 1L),
      AVERAGE);
  }
}
