package irvine.oeis.a250;

import irvine.math.z.Z;
import irvine.oeis.a098.A098550;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A250299 Parity of A098550.
 * @author Gregory Morse
 */
public class A250299 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A250299() {
    super(1, new A098550(), k -> Z.valueOf(k.isOdd() ? 1 : 0));
  }
}
