package irvine.oeis.a255;

import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A255057 The trunk of number-of-runs beanstalk, halved: a(n) = A255056(n)/2.
 * @author Gregory Morse
 */
public class A255057 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A255057() {
    super(0, new A255056(), Z::divide2);
  }
}
