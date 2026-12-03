package irvine.oeis.a342;

import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A342774 Length of n-th word in the ordering A342753 of all binary words.
 * @author Gregory Morse
 */
public class A342774 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A342774() {
    super(1, A342753.words(), w -> Z.valueOf(w.bitLength() - 1));
  }
}
