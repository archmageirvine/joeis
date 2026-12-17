package irvine.oeis.a320;

import irvine.oeis.partition.SolidTableaux;

/**
 * A320183 Number of solid standard Young tableaux of n cells and height &lt;= 6.
 * @author Gregory Morse
 */
public class A320183 extends SolidTableaux {

  /** Construct the sequence. */
  public A320183() {
    super(0, 6, Mode.AT_MOST);
  }
}
