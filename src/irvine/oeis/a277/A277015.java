package irvine.oeis.a277;

import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A277015 Numbers whose squares are present in A276573 (the infinite trunk of least squares beanstalk).
 * @author Gregory Morse
 */
public class A277015 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A277015() {
    super(0, new A277016(), Z::sqrt);
  }
}
