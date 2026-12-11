package irvine.oeis.a347;

import irvine.oeis.FixedPartComposition;
import irvine.oeis.a000.A000578;

/**
 * A347716 Number of compositions (ordered partitions) of n into at most 4 cubes.
 * @author Gregory Morse
 */
public class A347716 extends FixedPartComposition {

  /** Construct the sequence. */
  public A347716() {
    super(new A000578().skip(), 4);
  }
}
