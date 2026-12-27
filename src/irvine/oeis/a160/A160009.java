package irvine.oeis.a160;

import irvine.oeis.DistinctFactorProducts;
import irvine.oeis.PrependSequence;
import irvine.oeis.recur.LinearRecurrence;

/**
 * A160009 Numbers that are the product of distinct Fibonacci numbers.
 * @author Gregory Morse
 */
public class A160009 extends PrependSequence {

  /** Construct the sequence. */
  public A160009() {
    super(1, new DistinctFactorProducts(new LinearRecurrence(new long[] {1, 1}, new long[] {2, 3}), 0, Integer.MAX_VALUE), 0);
  }
}
