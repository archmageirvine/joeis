package irvine.oeis.a273;

import irvine.oeis.partition.SolidTableaux;

/**
 * A273585 Number of solid standard Young tableaux of n cells and height five.
 * @author Gregory Morse
 */
public class A273585 extends SolidTableaux {

  /** Construct the sequence. */
  public A273585() {
    super(5, 5, Mode.EXACT);
  }
}
