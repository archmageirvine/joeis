package irvine.oeis.a331;

import irvine.oeis.a032.A032020;
import irvine.oeis.transform.PairTransformSequence;

/**
 * A331711 Number of nonnegative integer matrices with 2 columns and any number of distinct nonzero rows with column sums n and columns in nonincreasing lexicographic order.
 * @author Gregory Morse
 */
public class A331711 extends PairTransformSequence {

  /** Construct the sequence. */
  public A331711() {
    super(0, new A331646(), new A032020(), (n, u, v) -> u.add(v).divide2());
  }
}
