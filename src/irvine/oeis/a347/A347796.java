package irvine.oeis.a347;

import irvine.oeis.FixedPartComposition;
import irvine.oeis.a018.A018252;

/**
 * A347796 Number of compositions (ordered partitions) of n into at most 3 nonprime parts.
 * @author Gregory Morse
 */
public class A347796 extends FixedPartComposition {

  /** Construct the sequence. */
  public A347796() {
    super(new A018252(), 3);
  }
}
