package irvine.oeis.a274;

import irvine.oeis.DistinctFactorProducts;
import irvine.oeis.recur.LinearRecurrence;

/**
 * A274288 Numbers that are a product of distinct numbers in row 4 of the Wythoff array, A035513.
 * @author Gregory Morse
 */
public class A274288 extends DistinctFactorProducts {

  /** Construct the sequence. */
  public A274288() {
    super(new LinearRecurrence(new long[] {1, 1}, new long[] {9, 15}), false);
  }
}
