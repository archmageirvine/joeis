package irvine.oeis.a342;

import irvine.math.z.Z;
import irvine.oeis.a341.A341334;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A342748 a(n) = sum of digits in the n-th word in A341334.
 * @author Gregory Morse
 */
public class A342748 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A342748() {
    super(1, A341334.words(), w -> Z.valueOf(w.bitCount() - 1));
  }
}
