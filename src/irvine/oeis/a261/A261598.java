package irvine.oeis.a261;

import irvine.math.function.Functions;
import irvine.oeis.a000.A000045;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A261598 Product of sexagesimal digits of Fibonacci numbers in base-60 representation.
 * @author Gregory Morse
 */
public class A261598 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A261598() {
    super(0, new A000045(), k -> Functions.DIGIT_PRODUCT.z(60, k));
  }
}
