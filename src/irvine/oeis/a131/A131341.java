package irvine.oeis.a131;

import irvine.math.function.Functions;
import irvine.oeis.a130.A130311;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A131341 Number of 0's in maximal Lucas representation (A130311) of n.
 * @author Gregory Morse
 */
public class A131341 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A131341() {
    super(1, new A130311().skip(1), v -> Functions.DIGIT_LENGTH.z(v).subtract(Functions.DIGIT_SUM.z(v)));
  }
}
