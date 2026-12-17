package irvine.oeis.a273;

import irvine.oeis.partition.SolidTableaux;

/**
 * A273583 Number of solid standard Young tableaux of n cells and height three.
 * @author Gregory Morse
 */
public class A273583 extends SolidTableaux {

  /** Construct the sequence. */
  public A273583() {
    super(3, 3, Mode.EXACT);
  }
}
