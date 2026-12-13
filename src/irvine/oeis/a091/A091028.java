package irvine.oeis.a091;

import irvine.oeis.a090.A090440;
import irvine.oeis.triangle.AlternatingRowSumSequence;

/**
 * A091028 Alternating row sums of array A090440 (generalized Stirling2 array (4,3)).
 * @author Gregory Morse
 */
public class A091028 extends AlternatingRowSumSequence {

  /** Construct the sequence. */
  public A091028() {
    super(1, new A090440(), n -> 3 * (n - 1) + 1);
  }
}
