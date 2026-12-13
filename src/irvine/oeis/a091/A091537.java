package irvine.oeis.a091;

import irvine.oeis.triangle.AlternatingRowSumSequence;

/**
 * A091537 Alternating row sums of array A091534 (generalized Stirling2 array (5,2)).
 * @author Gregory Morse
 */
public class A091537 extends AlternatingRowSumSequence {

  /** Construct the sequence. */
  public A091537() {
    super(1, new A091534(), n -> 2 * (n - 1) + 1);
  }
}
