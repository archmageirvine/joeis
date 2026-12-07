package irvine.oeis.a341;

import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A341259 Number of 0's in n-th word defined at A341258.
 * @author Gregory Morse
 */
public class A341259 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A341259() {
    super(1, A341258.words(), w -> Z.valueOf(w.bitLength() - w.bitCount()));
  }
}
