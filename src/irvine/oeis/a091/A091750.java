package irvine.oeis.a091;

import irvine.oeis.triangle.AlternatingRowSumSequence;

/**
 * A091750 Alternating row sums of array A091746 (generalized Stirling2 array (6,2)).
 * @author Gregory Morse
 */
public class A091750 extends AlternatingRowSumSequence {

  /** Construct the sequence. */
  public A091750() {
    super(1, new A091746(), n -> 2 * (n - 1) + 1);
  }
}
