package irvine.oeis.a324;

import irvine.math.z.Z;
import irvine.oeis.a308.A308092;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A324608 Number of 1's in binary expansion of A308092(n).
 * @author Gregory Morse
 */
public class A324608 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A324608() {
    super(1, new A308092(), k -> Z.valueOf(k.bitCount()));
  }
}
