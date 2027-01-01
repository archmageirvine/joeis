package irvine.oeis.a160;

import irvine.math.function.Functions;
import irvine.oeis.LambdaSequence;

/**
 * A160473 The p(n) sequence that is associated with the Eta triangle A160464.
 * @author Gregory Morse
 */
public class A160473 extends LambdaSequence {

  /** Construct the sequence. */
  public A160473() {
    super(2, n -> Functions.FACTORIAL.z(2 * n - 1).shiftRight(2 * n - 3 - (63 - Long.numberOfLeadingZeros(n - 1))));
  }
}
