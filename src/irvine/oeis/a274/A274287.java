package irvine.oeis.a274;

import irvine.oeis.DistinctFactorProducts;
import irvine.oeis.recur.LinearRecurrence;

/**
 * A274287 Numbers that are a product of distinct numbers in row 3 of the Wythoff array, A035513.
 * @author Gregory Morse
 */
public class A274287 extends DistinctFactorProducts {

  /** Construct the sequence. */
  public A274287() {
    super(new LinearRecurrence(new long[] {1, 1}, new long[] {6, 10}), false);
  }
}
