package irvine.oeis.a353;

import irvine.oeis.a000.A000578;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A353359 Number of ways to write the cube of n as a product of the terms of A332820 larger than 1; a(1) = 1 by convention (an empty product).
 * @author Gregory Morse
 */
public class A353359 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A353359() {
    super(1, new A353353(), new A000578());
  }
}
