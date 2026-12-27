package irvine.oeis.a274;

import irvine.oeis.DistinctFactorProducts;
import irvine.oeis.recur.LinearRecurrence;

/**
 * A274284 Numbers that are a product of distinct numbers in A006355.
 * @author Gregory Morse
 */
public class A274284 extends DistinctFactorProducts {

  /** Construct the sequence. */
  public A274284() {
    super(new LinearRecurrence(new long[] {1, 1}, new long[] {2, 4}), false);
  }
}
