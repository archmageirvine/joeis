package irvine.oeis.a274;

import irvine.oeis.DistinctFactorProducts;
import irvine.oeis.recur.LinearRecurrence;

/**
 * A274191 Numbers that are a product of distinct numbers in A022086.
 * @author Gregory Morse
 */
public class A274191 extends DistinctFactorProducts {

  /** Construct the sequence. */
  public A274191() {
    super(new LinearRecurrence(new long[] {1, 1}, new long[] {3, 6}), false);
  }
}
