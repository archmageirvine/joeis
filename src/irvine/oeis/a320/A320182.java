package irvine.oeis.a320;

import irvine.oeis.partition.SolidTableaux;

/**
 * A320182 Number of solid standard Young tableaux of n cells and height &lt;= 5.
 * @author Gregory Morse
 */
public class A320182 extends SolidTableaux {

  /** Construct the sequence. */
  public A320182() {
    super(0, 5, Mode.AT_MOST);
  }
}
