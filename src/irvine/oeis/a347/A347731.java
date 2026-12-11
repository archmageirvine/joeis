package irvine.oeis.a347;

import irvine.oeis.FixedPartComposition;
import irvine.oeis.a000.A000217;

/**
 * A347731 Number of compositions (ordered partitions) of n into at most 3 triangular numbers.
 * @author Gregory Morse
 */
public class A347731 extends FixedPartComposition {

  /** Construct the sequence. */
  public A347731() {
    super(new A000217().skip(), 3);
  }
}
