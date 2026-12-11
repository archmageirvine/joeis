package irvine.oeis.a347;

import irvine.oeis.FixedPartComposition;
import irvine.oeis.a000.A000578;

/**
 * A347729 Number of compositions (ordered partitions) of n into at most 6 cubes.
 * @author Gregory Morse
 */
public class A347729 extends FixedPartComposition {

  /** Construct the sequence. */
  public A347729() {
    super(new A000578().skip(), 6);
  }
}
