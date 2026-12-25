package irvine.oeis.a341;

import irvine.math.z.Z;
import irvine.oeis.PartialSumSequence;
import irvine.oeis.a308.A308092;
import irvine.oeis.transform.RunLengthTransform;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A341406 Run lengths of the bits in A308092, read in binary.
 * @author Gregory Morse
 */
public class A341406 extends RunLengthTransform {

  /** Construct the sequence. */
  public A341406() {
    super(1, new SimpleTransformSequence(1, new PartialSumSequence(1, new A308092()),
      k -> k.isEven() ? Z.ZERO : Z.ONE));
  }
}
