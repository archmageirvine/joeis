package irvine.oeis.a354;

import irvine.math.function.Functions;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A354527 a(n) = A001221(n) - A354512(n).
 * @author Gregory Morse
 */
public class A354527 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A354527() {
    super(1, new A354512(), (k, n) -> Functions.OMEGA.z(k).subtract(n));
  }
}
