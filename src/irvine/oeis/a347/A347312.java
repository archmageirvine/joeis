package irvine.oeis.a347;

import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A347312 Parity of A347113.
 * @author Gregory Morse
 */
public class A347312 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A347312() {
    super(1, new A347113(), k -> k.isOdd() ? Z.ONE : Z.ZERO);
  }
}
