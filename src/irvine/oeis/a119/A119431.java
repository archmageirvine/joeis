package irvine.oeis.a119;

import irvine.oeis.a054.A054741;
import irvine.oeis.transform.PrimitiveDivisibilitySequence;

/**
 * A119431 Primitive elements of A054741.
 * @author Gregory Morse
 */
public class A119431 extends PrimitiveDivisibilitySequence {

  /** Construct the sequence. */
  public A119431() {
    super(1, new A054741());
  }
}
