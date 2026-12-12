package irvine.oeis.a347;

import irvine.oeis.FixedPartComposition;
import irvine.oeis.a018.A018252;

/**
 * A347798 Number of compositions (ordered partitions) of n into at most 5 nonprime parts.
 * @author Gregory Morse
 */
public class A347798 extends FixedPartComposition {

  /** Construct the sequence. */
  public A347798() {
    super(new A018252(), 5);
  }
}
