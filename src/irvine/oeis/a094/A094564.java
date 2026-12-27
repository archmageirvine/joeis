package irvine.oeis.a094;

import irvine.oeis.DistinctFactorProducts;
import irvine.oeis.recur.LinearRecurrence;

/**
 * A094564 Triple products of distinct Fibonacci numbers: F(i)F(j)F(k), 2&lt;=i&lt;j&lt;k.
 * @author Gregory Morse
 */
public class A094564 extends DistinctFactorProducts {

  /** Construct the sequence. */
  public A094564() {
    super(new LinearRecurrence(new long[] {1, 1}, new long[] {2, 3}), 2, 3);
  }
}
