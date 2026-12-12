package irvine.oeis.a090;

import irvine.oeis.a078.A078740;
import irvine.oeis.triangle.AlternatingRowSumSequence;

/**
 * A090437 Alternating row sums of array A078740 ((3,2)-Stirling2).
 * @author Gregory Morse
 */
public class A090437 extends AlternatingRowSumSequence {

  /** Construct the sequence. */
  public A090437() {
    super(1, new A078740(), n -> 2 * (n - 1) + 1);
  }
}
