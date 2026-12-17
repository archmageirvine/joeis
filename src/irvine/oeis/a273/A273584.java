package irvine.oeis.a273;

import irvine.oeis.partition.SolidTableaux;

/**
 * A273584 Number of solid standard Young tableaux of n cells and height four.
 * @author Gregory Morse
 */
public class A273584 extends SolidTableaux {

  /** Construct the sequence. */
  public A273584() {
    super(4, 4, Mode.EXACT);
  }
}
