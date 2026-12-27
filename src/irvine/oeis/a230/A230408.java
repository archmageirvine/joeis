package irvine.oeis.a230;

import irvine.math.z.Z;
import irvine.oeis.PartialSumSequence;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A230408 Partial sums of absolute values of A230407.
 * @author Gregory Morse
 */
public class A230408 extends PartialSumSequence {

  /** Construct the sequence. */
  public A230408() {
    super(0, new SimpleTransformSequence(0, new A230407(), Z::abs));
  }
}
