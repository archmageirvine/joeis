package irvine.oeis.a273;

import irvine.oeis.partition.SolidTableaux;

/**
 * A273588 Number of solid standard Young tableaux of n cells and height eight.
 * @author Gregory Morse
 */
public class A273588 extends SolidTableaux {

  /** Construct the sequence. */
  public A273588() {
    super(8, 8, Mode.EXACT);
  }
}
