package irvine.oeis.a347;

import irvine.oeis.FixedPartComposition;
import irvine.oeis.a018.A018252;

/**
 * A347799 Number of compositions (ordered partitions) of n into at most 6 nonprime parts.
 * @author Gregory Morse
 */
public class A347799 extends FixedPartComposition {

  /** Construct the sequence. */
  public A347799() {
    super(new A018252(), 6);
  }
}
