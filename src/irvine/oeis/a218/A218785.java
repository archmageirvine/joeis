package irvine.oeis.a218;

import irvine.math.z.Z;
import irvine.oeis.PartialSumSequence;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A218785 Partial sums of absolute values of A218618.
 * @author Gregory Morse
 */
public class A218785 extends PartialSumSequence {

  /** Construct the sequence. */
  public A218785() {
    super(0, new SimpleTransformSequence(0, new A218618(), Z::abs));
  }
}
