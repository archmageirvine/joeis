package irvine.oeis.a347;

import irvine.oeis.FixedPartComposition;
import irvine.oeis.a000.A000079;

/**
 * A347786 Number of compositions (ordered partitions) of n into at most 5 powers of 2.
 * @author Gregory Morse
 */
public class A347786 extends FixedPartComposition {

  /** Construct the sequence. */
  public A347786() {
    super(new A000079(), 5);
  }
}
