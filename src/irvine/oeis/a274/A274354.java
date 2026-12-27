package irvine.oeis.a274;

import irvine.oeis.recur.LinearRecurrence;
import irvine.oeis.transform.DistinctFactorProductLength;

/**
 * A274354 Number of factors L(i) &gt; 1 of A274281(n), where L = A000032 (Lucas numbers, 2,1,3,4,..., with 1 excluded).
 * @author Gregory Morse
 */
public class A274354 extends DistinctFactorProductLength {

  /** Construct the sequence. */
  public A274354() {
    super(new A274281().skip(1), () -> new LinearRecurrence(new long[] {1, 1}, new long[] {3, 4}, 2));
  }
}
