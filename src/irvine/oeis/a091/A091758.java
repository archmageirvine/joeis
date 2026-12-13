package irvine.oeis.a091;

import irvine.oeis.a092.A092077;
import irvine.oeis.triangle.AlternatingRowSumSequence;

/**
 * A091758 Alternating row sums of array A092077 ((8,2)-Stirling2).
 * @author Gregory Morse
 */
public class A091758 extends AlternatingRowSumSequence {

  /** Construct the sequence. */
  public A091758() {
    super(1, new A092077(), n -> 2 * (n - 1) + 1);
  }
}
