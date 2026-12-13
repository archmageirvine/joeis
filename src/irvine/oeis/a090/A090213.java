package irvine.oeis.a090;

import irvine.oeis.triangle.AlternatingRowSumSequence;

/**
 * A090213 Alternating row sums of array A090214 ((4,4)-Stirling2).
 * @author Gregory Morse
 */
public class A090213 extends AlternatingRowSumSequence {

  /** Construct the sequence. */
  public A090213() {
    super(1, new A090214(), n -> 4 * (n - 1) + 1);
  }
}
