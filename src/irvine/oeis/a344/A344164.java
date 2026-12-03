package irvine.oeis.a344;

import irvine.math.z.Z;
import irvine.oeis.a342.A342910;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A344164 a(n) = sum of the digits of n-th word in A342910.
 * @author Gregory Morse
 */
public class A344164 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A344164() {
    super(1, A342910.words(), w -> Z.valueOf(w.bitCount() - 1));
  }
}
