package irvine.oeis.a347;

import irvine.oeis.FixedPartComposition;
import irvine.oeis.a000.A000217;

/**
 * A347732 Number of compositions (ordered partitions) of n into at most 4 triangular numbers.
 * @author Gregory Morse
 */
public class A347732 extends FixedPartComposition {

  /** Construct the sequence. */
  public A347732() {
    super(new A000217().skip(), 4);
  }
}
