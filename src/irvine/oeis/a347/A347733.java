package irvine.oeis.a347;

import irvine.oeis.FixedPartComposition;
import irvine.oeis.a000.A000217;

/**
 * A347733 Number of compositions (ordered partitions) of n into at most 5 triangular numbers.
 * @author Gregory Morse
 */
public class A347733 extends FixedPartComposition {

  /** Construct the sequence. */
  public A347733() {
    super(new A000217().skip(), 5);
  }
}
