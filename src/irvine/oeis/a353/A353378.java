package irvine.oeis.a353;

import irvine.oeis.a000.A000290;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A353378 Number of ways to write the square of n as a product of the terms of A345452 larger than 1; a(1) = 1 by convention (an empty product).
 * @author Gregory Morse
 */
public class A353378 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A353378() {
    super(1, new A353377(), new A000290());
  }
}
