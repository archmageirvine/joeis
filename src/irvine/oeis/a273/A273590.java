package irvine.oeis.a273;

import irvine.oeis.partition.SolidTableaux;

/**
 * A273590 Number of solid standard Young tableaux of n cells and height ten.
 * @author Gregory Morse
 */
public class A273590 extends SolidTableaux {

  /** Construct the sequence. */
  public A273590() {
    super(10, 10, Mode.EXACT);
  }
}
