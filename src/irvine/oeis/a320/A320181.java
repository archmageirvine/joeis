package irvine.oeis.a320;

import irvine.oeis.partition.SolidTableaux;

/**
 * A320181 Number of solid standard Young tableaux of n cells and height &lt;= 4.
 * @author Gregory Morse
 */
public class A320181 extends SolidTableaux {

  /** Construct the sequence. */
  public A320181() {
    super(0, 4, Mode.AT_MOST);
  }
}
