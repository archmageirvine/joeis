package irvine.oeis.a101;

import irvine.oeis.PartialSumSequence;

/**
 * A101696 a(n) = Sum_{i=1,n} (i-th i-almost prime). Cumulative sums of A101695.
 * @author Gregory Morse
 */
public class A101696 extends PartialSumSequence {

  /** Construct the sequence. */
  public A101696() {
    super(1, new A101695());
  }
}
