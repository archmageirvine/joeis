package irvine.oeis.a347;

import irvine.oeis.FixedPartComposition;
import irvine.oeis.a000.A000578;

/**
 * A347714 Number of compositions (ordered partitions) of n into at most 2 cubes.
 * @author Gregory Morse
 */
public class A347714 extends FixedPartComposition {

  /** Construct the sequence. */
  public A347714() {
    super(new A000578().skip(), 2);
  }
}
