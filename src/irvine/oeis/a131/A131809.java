package irvine.oeis.a131;

import irvine.math.function.Functions;
import irvine.oeis.a000.A000108;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A131809 Multiplicative persistence of Catalan numbers.
 * @author Gregory Morse
 */
public class A131809 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A131809() {
    super(0, new A000108(), n -> Functions.DIGIT_PRODUCT_PERSISTENCE.z(n));
  }
}
