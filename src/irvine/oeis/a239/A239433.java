package irvine.oeis.a239;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a099.A099302;

/**
 * A239433 Numbers m with at least one integer solution for x' = m, where x' is the arithmetic derivative of x (cf. A003415).
 * @author Gregory Morse
 */
public class A239433 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A239433() {
    super(1, 2, new A099302(), v -> !v.isZero());
  }
}
