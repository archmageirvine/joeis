package irvine.oeis.a274;

import irvine.oeis.DistinctFactorProducts;
import irvine.oeis.recur.LinearRecurrence;

/**
 * A274283 Numbers that are a product of distinct numbers in A022095.
 * @author Gregory Morse
 */
public class A274283 extends DistinctFactorProducts {

  /** Construct the sequence. */
  public A274283() {
    super(new LinearRecurrence(new long[] {1, 1}, new long[] {1, 5}), true);
  }
}
