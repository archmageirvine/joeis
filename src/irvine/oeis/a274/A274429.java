package irvine.oeis.a274;

import irvine.oeis.DistinctFactorProducts;
import irvine.oeis.UnionSequence;
import irvine.oeis.recur.LinearRecurrence;

/**
 * A274429 Numbers that are a product of two distinct Fibonacci numbers &gt;1 or two distinct Lucas numbers &gt; 0 (excluding 2).
 * @author Gregory Morse
 */
public class A274429 extends UnionSequence {

  /** Construct the sequence. */
  public A274429() {
    super(new DistinctFactorProducts(new LinearRecurrence(new long[] {1, 1}, new long[] {2, 3}), 2, 2),
      new DistinctFactorProducts(new LinearRecurrence(new long[] {1, 1}, new long[] {3, 4}), 1, 2));
  }
}
