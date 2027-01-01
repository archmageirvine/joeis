package irvine.oeis.a096;

import irvine.math.z.Z;
import irvine.oeis.a028.A028832;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A096492 Number of distinct terms in continued fraction period of square root of n.
 * @author Gregory Morse
 */
public class A096492 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A096492() {
    super(1, new A028832(), v -> v.max(Z.ONE));
  }
}
