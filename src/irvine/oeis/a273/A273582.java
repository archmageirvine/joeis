package irvine.oeis.a273;

import irvine.oeis.partition.SolidTableaux;

/**
 * A273582 Number of solid standard Young tableaux of n cells and height two.
 * @author Gregory Morse
 */
public class A273582 extends SolidTableaux {

  /** Construct the sequence. */
  public A273582() {
    super(2, 2, Mode.EXACT);
  }
}
