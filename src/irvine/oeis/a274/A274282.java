package irvine.oeis.a274;

import irvine.oeis.DistinctFactorProducts;
import irvine.oeis.recur.LinearRecurrence;

/**
 * A274282 Numbers that are a product of distinct numbers in A000285.
 * @author Gregory Morse
 */
public class A274282 extends DistinctFactorProducts {

  /** Construct the sequence. */
  public A274282() {
    super(new LinearRecurrence(new long[] {1, 1}, new long[] {1, 4}), true);
  }
}
