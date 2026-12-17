package irvine.oeis.a320;

import irvine.oeis.partition.SolidTableaux;

/**
 * A320187 Number of solid standard Young tableaux of n cells and height &lt;= 10.
 * @author Gregory Morse
 */
public class A320187 extends SolidTableaux {

  /** Construct the sequence. */
  public A320187() {
    super(0, 10, Mode.AT_MOST);
  }
}
