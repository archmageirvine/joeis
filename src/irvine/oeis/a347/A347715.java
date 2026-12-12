package irvine.oeis.a347;

import irvine.oeis.FixedPartComposition;
import irvine.oeis.a000.A000578;

/**
 * A347715 Number of compositions (ordered partitions) of n into at most 3 cubes.
 * @author Gregory Morse
 */
public class A347715 extends FixedPartComposition {

  /** Construct the sequence. */
  public A347715() {
    super(new A000578().skip(), 3);
  }
}
