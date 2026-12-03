package irvine.oeis.a344;

import irvine.math.z.Z;
import irvine.oeis.a342.A342910;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A344150 Length of the n-th word in A342910.
 * @author Gregory Morse
 */
public class A344150 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A344150() {
    super(1, A342910.words(), w -> Z.valueOf(w.bitLength() - 1));
  }
}
