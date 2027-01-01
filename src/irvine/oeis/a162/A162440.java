package irvine.oeis.a162;

import irvine.math.function.Functions;
import irvine.oeis.LambdaSequence;

/**
 * A162440 The pg(n) sequence that is associated with the Eta triangle A160464.
 * @author Gregory Morse
 */
public class A162440 extends LambdaSequence {

  /** Construct the sequence. */
  public A162440() {
    super(2, n -> Functions.FACTORIAL.z(n - 1).square().shiftLeft(64 - Long.numberOfLeadingZeros(n - 1)));
  }
}
