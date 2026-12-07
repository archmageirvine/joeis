package irvine.oeis.a378;

import irvine.math.function.Functions;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A378653 a(n) = A378648(n) - sigma(n).
 * @author Gregory Morse
 */
public class A378653 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A378653() {
    super(1, new A378648(), (n, v) -> v.subtract(Functions.SIGMA1.z(n)));
  }
}
