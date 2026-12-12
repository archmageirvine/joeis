package irvine.oeis.a347;

import irvine.oeis.FixedPartComposition;
import irvine.oeis.a000.A000040;

/**
 * A347743 Number of compositions (ordered partitions) of n into at most 6 prime parts.
 * @author Gregory Morse
 */
public class A347743 extends FixedPartComposition {

  /** Construct the sequence. */
  public A347743() {
    super(new A000040(), 6);
  }
}
