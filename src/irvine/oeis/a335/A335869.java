package irvine.oeis.a335;

import irvine.oeis.a275.A275608;
import irvine.oeis.transform.PrimitiveDivisibilitySequence;

/**
 * A335869 Primitive terms of A275608.
 * @author Gregory Morse
 */
public class A335869 extends PrimitiveDivisibilitySequence {

  /** Construct the sequence. */
  public A335869() {
    super(1, new A275608());
  }
}
