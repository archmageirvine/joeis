package irvine.oeis.a378;

import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A378430 a(n) = Sqrt(A378984(n)).
 * @author Gregory Morse
 */
public class A378430 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A378430() {
    super(1, new A378984(), Z::sqrt);
  }
}
