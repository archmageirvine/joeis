package irvine.oeis.a213;

import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A213724 Largest natural number x such that x = n + A000120(x), or zero if no such number exists.
 * @author Gregory Morse
 */
public class A213724 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A213724() {
    super(0, new A213723(), (n, k) -> n == 0 || !k.isZero() ? k.add(1) : Z.ZERO);
  }
}
