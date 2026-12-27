package irvine.oeis.a274;

import irvine.oeis.DistinctFactorProducts;
import irvine.oeis.recur.LinearRecurrence;

/**
 * A274286 Numbers that are a product of distinct numbers in row 2 of the Wythoff array, A035513.
 * @author Gregory Morse
 */
public class A274286 extends DistinctFactorProducts {

  /** Construct the sequence. */
  public A274286() {
    super(new LinearRecurrence(new long[] {1, 1}, new long[] {4, 7}), false);
  }
}
