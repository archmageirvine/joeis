package irvine.oeis.a273;

import irvine.oeis.partition.SolidTableaux;

/**
 * A273589 Number of solid standard Young tableaux of n cells and height nine.
 * @author Gregory Morse
 */
public class A273589 extends SolidTableaux {

  /** Construct the sequence. */
  public A273589() {
    super(9, 9, Mode.EXACT);
  }
}
