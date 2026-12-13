package irvine.oeis.a090;

import irvine.oeis.triangle.AlternatingRowSumSequence;

/**
 * A090218 Alternating row sums of array A090216 (generalized Stirling2 array S_{5,5}(n,m)).
 * @author Gregory Morse
 */
public class A090218 extends AlternatingRowSumSequence {

  /** Construct the sequence. */
  public A090218() {
    super(1, new A090216(), n -> 5 * (n - 1) + 1);
  }
}
