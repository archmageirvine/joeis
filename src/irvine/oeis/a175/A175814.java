package irvine.oeis.a175;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.PartialSumSequence;
import irvine.oeis.a001.A001113;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A175814 Numbers k such that the first k decimal digits of e contain equal numbers of even and odd decimal digits.
 * @author Gregory Morse
 */
public class A175814 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A175814() {
    super(1, 1, new PartialSumSequence(1, new SimpleTransformSequence(1, new A001113(), v -> v.isEven() ? Z.ONE : Z.NEG_ONE)), 0);
  }
}
