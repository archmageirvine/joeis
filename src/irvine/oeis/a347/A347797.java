package irvine.oeis.a347;

import irvine.oeis.FixedPartComposition;
import irvine.oeis.a018.A018252;

/**
 * A347797 Number of compositions (ordered partitions) of n into at most 4 nonprime parts.
 * @author Gregory Morse
 */
public class A347797 extends FixedPartComposition {

  /** Construct the sequence. */
  public A347797() {
    super(new A018252(), 4);
  }
}
