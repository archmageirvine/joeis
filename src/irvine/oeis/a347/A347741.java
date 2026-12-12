package irvine.oeis.a347;

import irvine.oeis.FixedPartComposition;
import irvine.oeis.a000.A000040;

/**
 * A347741 Number of compositions (ordered partitions) of n into at most 4 prime parts.
 * @author Gregory Morse
 */
public class A347741 extends FixedPartComposition {

  /** Construct the sequence. */
  public A347741() {
    super(new A000040(), 4);
  }
}
