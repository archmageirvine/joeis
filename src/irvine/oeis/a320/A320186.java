package irvine.oeis.a320;

import irvine.oeis.partition.SolidTableaux;

/**
 * A320186 Number of solid standard Young tableaux of n cells and height &lt;= 9.
 * @author Gregory Morse
 */
public class A320186 extends SolidTableaux {

  /** Construct the sequence. */
  public A320186() {
    super(0, 9, Mode.AT_MOST);
  }
}
