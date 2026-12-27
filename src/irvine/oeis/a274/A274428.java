package irvine.oeis.a274;

import irvine.oeis.DistinctFactorProducts;
import irvine.oeis.recur.LinearRecurrence;

/**
 * A274428 Positions in A274426 of products of distinct Lucas numbers &gt; 1.
 * @author Gregory Morse
 */
public class A274428 extends A274427 {

  /** Construct the sequence. */
  public A274428() {
    super(new A274426(), new DistinctFactorProducts(new LinearRecurrence(new long[] {1, 1}, new long[] {3, 4}), 2, 2));
  }
}
