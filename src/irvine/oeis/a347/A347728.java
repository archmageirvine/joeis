package irvine.oeis.a347;

import irvine.oeis.FixedPartComposition;
import irvine.oeis.a000.A000578;

/**
 * A347728 Number of compositions (ordered partitions) of n into at most 5 cubes.
 * @author Gregory Morse
 */
public class A347728 extends FixedPartComposition {

  /** Construct the sequence. */
  public A347728() {
    super(new A000578().skip(), 5);
  }
}
