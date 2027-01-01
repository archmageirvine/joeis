package irvine.oeis.a272;

import irvine.oeis.a238.A238453;
import irvine.oeis.transform.AffineSubsequence;
import irvine.oeis.triangle.AlternatingRowSumSequence;

/**
 * A272177 Alternating row sum of row 2n in A238453.
 * @author Gregory Morse
 */
public class A272177 extends AffineSubsequence {

  /** Construct the sequence. */
  public A272177() {
    super(0, new AlternatingRowSumSequence(0, new A238453(), n -> n + 1), 2, 0);
  }
}
