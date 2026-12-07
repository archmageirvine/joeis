package irvine.oeis.a266;

import irvine.oeis.DifferenceSequence;
import irvine.oeis.a265.A265899;

/**
 * A266119 First differences of A265899.
 * @author Gregory Morse
 */
public class A266119 extends DifferenceSequence {

  /** Construct the sequence. */
  public A266119() {
    super(1, new A265899());
  }
}
