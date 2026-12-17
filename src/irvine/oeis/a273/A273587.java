package irvine.oeis.a273;

import irvine.oeis.partition.SolidTableaux;

/**
 * A273587 Number of solid standard Young tableaux of n cells and height seven.
 * @author Gregory Morse
 */
public class A273587 extends SolidTableaux {

  /** Construct the sequence. */
  public A273587() {
    super(7, 7, Mode.EXACT);
  }
}
