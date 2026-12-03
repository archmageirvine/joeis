package irvine.oeis.a342;

import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A342788 a(n) = sum of the digits of n-th word in A342753.
 * @author Gregory Morse
 */
public class A342788 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A342788() {
    super(1, A342753.words(), w -> Z.valueOf(w.bitCount() - 1));
  }
}
