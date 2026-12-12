package irvine.oeis.a091;

import irvine.oeis.triangle.AlternatingRowSumSequence;

/**
 * A091751 Alternating row sums of array A091747 (generalized Stirling2 array (7,2)).
 * @author Gregory Morse
 */
public class A091751 extends AlternatingRowSumSequence {

  /** Construct the sequence. */
  public A091751() {
    super(1, new A091747(), n -> 2 * (n - 1) + 1);
  }
}
