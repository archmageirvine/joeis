package irvine.oeis.a353;

import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A353808
 * @author Gregory Morse
 */
public class A353808 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A353808() {
    super(new A353801(), n -> n.isOne() ? Z.ZERO : Z.ONE);
  }
}
