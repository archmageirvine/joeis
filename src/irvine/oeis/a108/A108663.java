package irvine.oeis.a108;

import irvine.math.z.Z;
import irvine.oeis.a000.A000796;
import irvine.oeis.transform.RunLengthTransform;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A108663 In the decimal expansion of Pi, lengths of sublists with alternative parity.
 * @author Gregory Morse
 */
public class A108663 extends RunLengthTransform {

  /** Construct the sequence. */
  public A108663() {
    super(1, new SimpleTransformSequence(1, new A000796(), v -> v.and(Z.ONE)));
  }
}
