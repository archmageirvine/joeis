package irvine.oeis.a379;

import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A379118
 * @author Gregory Morse
 */
public class A379118 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A379118() {
    super(1, new A379113(), v -> v.isOne() ? Z.ZERO : Z.ONE);
  }
}
