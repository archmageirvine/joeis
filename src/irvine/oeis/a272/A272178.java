package irvine.oeis.a272;

import irvine.math.z.Z;
import irvine.oeis.a238.A238498;
import irvine.oeis.transform.AffineSubsequence;
import irvine.oeis.transform.SimpleTransformSequence;
import irvine.oeis.triangle.AlternatingRowSumSequence;

/**
 * A272178 Absolute value of alternating row sum of row 2n in A238498.
 * @author Gregory Morse
 */
public class A272178 extends AffineSubsequence {

  /** Construct the sequence. */
  public A272178() {
    super(0, new SimpleTransformSequence(0, new AlternatingRowSumSequence(0, new A238498(), n -> n + 1), Z::abs), 2, 0);
  }
}
