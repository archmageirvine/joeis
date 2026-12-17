package irvine.oeis.a273;

import irvine.oeis.partition.SolidTableaux;

/**
 * A273591 Number of solid standard Young tableaux of 2n cells and height n.
 * @author Gregory Morse
 */
public class A273591 extends SolidTableaux {

  /** Construct the sequence. */
  public A273591() {
    super(0, -2, Mode.EXACT);
  }
}
