package irvine.oeis.a131;

import irvine.math.function.Functions;
import irvine.oeis.a130.A130311;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A131343 Number of 1's in maximal Lucas representation (A130311) of n.
 * @author Gregory Morse
 */
public class A131343 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A131343() {
    super(0, new A130311(), v -> Functions.DIGIT_SUM.z(v));
  }
}
