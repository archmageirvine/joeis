package irvine.oeis.a347;

import irvine.oeis.FixedPartComposition;
import irvine.oeis.a000.A000040;

/**
 * A347739 Number of compositions (ordered partitions) of n into at most 2 prime parts.
 * @author Gregory Morse
 */
public class A347739 extends FixedPartComposition {

  /** Construct the sequence. */
  public A347739() {
    super(new A000040(), 2);
  }
}
