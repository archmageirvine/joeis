package irvine.oeis.a274;

import irvine.oeis.DistinctFactorProducts;
import irvine.oeis.recur.LinearRecurrence;

/**
 * A274281 Numbers that are a product of distinct Lucas numbers (2,1,3,4,7,11,...).
 * @author Gregory Morse
 */
public class A274281 extends DistinctFactorProducts {

  /** Construct the sequence. */
  public A274281() {
    super(new LinearRecurrence(new long[] {1, 1}, new long[] {3, 4}, 2), true);
  }
}
