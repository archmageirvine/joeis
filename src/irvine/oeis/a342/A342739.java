package irvine.oeis.a342;

import irvine.math.z.Z;
import irvine.oeis.a341.A341334;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A342739 Length of n-th word in the ordering A341334 of all binary words.
 * @author Gregory Morse
 */
public class A342739 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A342739() {
    super(1, A341334.words(), w -> Z.valueOf(w.bitLength() - 1));
  }
}
