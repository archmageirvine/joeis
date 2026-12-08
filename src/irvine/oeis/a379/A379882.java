package irvine.oeis.a379;

import irvine.math.z.Z;
import irvine.oeis.a377.A377091;
import irvine.oeis.transform.RunLengthTransform;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A379882 a(n) is the length of the n-th maximal run of consecutive terms of A377091 with the same sign.
 * @author Gregory Morse
 */
public class A379882 extends RunLengthTransform {

  /** Construct the sequence. */
  public A379882() {
    super(1, new SimpleTransformSequence(new A377091(), k -> Z.valueOf(k.signum())));
  }
}
