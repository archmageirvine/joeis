package irvine.oeis.a320;

import irvine.oeis.partition.SolidTableaux;

/**
 * A320180 Number of solid standard Young tableaux of n cells and height &lt;= 3.
 * @author Gregory Morse
 */
public class A320180 extends SolidTableaux {

  /** Construct the sequence. */
  public A320180() {
    super(0, 3, Mode.AT_MOST);
  }
}
