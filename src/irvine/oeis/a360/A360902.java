package irvine.oeis.a360;

import irvine.math.function.Functions;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a005.A005361;

/**
 * A360902 Numbers with the same number of squarefree divisors and powerful divisors.
 * @author Gregory Morse
 */
public class A360902 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A360902() {
    super(1, 1, new A005361(), (k, v) -> v.equals(Functions.USIGMA0.z(k)));
  }
}
