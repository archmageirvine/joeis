package irvine.oeis.a320;

import irvine.oeis.partition.SolidTableaux;

/**
 * A320185 Number of solid standard Young tableaux of n cells and height &lt;= 8.
 * @author Gregory Morse
 */
public class A320185 extends SolidTableaux {

  /** Construct the sequence. */
  public A320185() {
    super(0, 8, Mode.AT_MOST);
  }
}
