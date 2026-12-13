package irvine.oeis.a090;

import irvine.oeis.a078.A078739;
import irvine.oeis.triangle.AlternatingRowSumSequence;

/**
 * A090211 Alternating row sums of array A078739 ((2,2)-Stirling2).
 * @author Gregory Morse
 */
public class A090211 extends AlternatingRowSumSequence {

  /** Construct the sequence. */
  public A090211() {
    super(1, new A078739(), n -> 2 * (n - 1) + 1);
  }
}
