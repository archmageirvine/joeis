package irvine.oeis.a131;

import irvine.math.function.Functions;
import irvine.oeis.a130.A130310;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A131340 Number of 0's in minimal Lucas representation (A130310) of n.
 * @author Gregory Morse
 */
public class A131340 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A131340() {
    super(1, new A130310().skip(1), v -> Functions.DIGIT_LENGTH.z(v).subtract(Functions.DIGIT_SUM.z(v)));
  }
}
