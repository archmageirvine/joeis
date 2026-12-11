package irvine.oeis.a347;

import irvine.oeis.FixedPartComposition;
import irvine.oeis.a000.A000217;

/**
 * A347734 Number of compositions (ordered partitions) of n into at most 6 triangular numbers.
 * @author Gregory Morse
 */
public class A347734 extends FixedPartComposition {

  /** Construct the sequence. */
  public A347734() {
    super(new A000217().skip(), 6);
  }
}
