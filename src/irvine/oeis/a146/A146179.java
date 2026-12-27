package irvine.oeis.a146;

import irvine.math.function.Functions;
import irvine.oeis.a002.A002064;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A146179 Digit sums of Cullen numbers.
 * @author Gregory Morse
 */
public class A146179 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A146179() {
    super(1, new A002064(), v -> Functions.DIGIT_SUM.z(v));
  }
}
