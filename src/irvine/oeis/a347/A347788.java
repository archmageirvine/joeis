package irvine.oeis.a347;

import irvine.oeis.FixedPartComposition;
import irvine.oeis.a018.A018252;

/**
 * A347788 Number of compositions (ordered partitions) of n into at most 2 nonprime parts.
 * @author Gregory Morse
 */
public class A347788 extends FixedPartComposition {

  /** Construct the sequence. */
  public A347788() {
    super(new A018252(), 2);
  }
}
