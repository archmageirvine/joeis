package irvine.oeis.a320;

import irvine.oeis.partition.SolidTableaux;

/**
 * A320184 Number of solid standard Young tableaux of n cells and height &lt;= 7.
 * @author Gregory Morse
 */
public class A320184 extends SolidTableaux {

  /** Construct the sequence. */
  public A320184() {
    super(0, 7, Mode.AT_MOST);
  }
}
