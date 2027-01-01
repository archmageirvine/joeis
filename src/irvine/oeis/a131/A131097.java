package irvine.oeis.a131;

import irvine.math.function.Functions;
import irvine.oeis.a003.A003586;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A131097 Sum of digits of 3-smooth numbers in ternary representation.
 * @author Gregory Morse
 */
public class A131097 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A131097() {
    super(1, new A003586(), n -> Functions.DIGIT_SUM.z(3, n));
  }
}
