package irvine.oeis.a331;

import irvine.oeis.a032.A032020;
import irvine.oeis.transform.PairTransformSequence;

/**
 * A331706 Number of nonnegative integer matrices with 2 distinct columns and any number of distinct nonzero rows with column sums n and columns in decreasing lexicographic order.
 * @author Gregory Morse
 */
public class A331706 extends PairTransformSequence {

  /** Construct the sequence. */
  public A331706() {
    super(0, new A331646(), new A032020(), (n, u, v) -> u.subtract(v).divide2());
  }
}
