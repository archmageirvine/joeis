package irvine.oeis.a274;

import irvine.oeis.DistinctFactorProducts;
import irvine.oeis.recur.LinearRecurrence;

/**
 * A274285 Numbers that are a product of distinct numbers in A013655.
 * @author Gregory Morse
 */
public class A274285 extends DistinctFactorProducts {

  /** Construct the sequence. */
  public A274285() {
    super(new LinearRecurrence(new long[] {1, 1}, new long[] {2, 5}), false);
  }
}
