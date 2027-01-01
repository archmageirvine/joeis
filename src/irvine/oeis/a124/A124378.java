package irvine.oeis.a124;

import irvine.oeis.a064.A064362;
import irvine.oeis.transform.PrimitiveDivisibilitySequence;

/**
 * A124378 Primitive elements of A064362.
 * @author Gregory Morse
 */
public class A124378 extends PrimitiveDivisibilitySequence {

  /** Construct the sequence. */
  public A124378() {
    super(1, new A064362());
  }
}
