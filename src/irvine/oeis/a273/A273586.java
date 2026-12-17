package irvine.oeis.a273;

import irvine.oeis.partition.SolidTableaux;

/**
 * A273586 Number of solid standard Young tableaux of n cells and height six.
 * @author Gregory Morse
 */
public class A273586 extends SolidTableaux {

  /** Construct the sequence. */
  public A273586() {
    super(6, 6, Mode.EXACT);
  }
}
