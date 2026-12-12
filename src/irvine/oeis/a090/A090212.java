package irvine.oeis.a090;

import irvine.oeis.a078.A078741;
import irvine.oeis.triangle.AlternatingRowSumSequence;

/**
 * A090212 Alternating row sums of array A078741 ((3,3)-Stirling2).
 * @author Gregory Morse
 */
public class A090212 extends AlternatingRowSumSequence {

  /** Construct the sequence. */
  public A090212() {
    super(1, new A078741(), n -> 3 * (n - 1) + 1);
  }
}
