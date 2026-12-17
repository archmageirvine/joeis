package irvine.oeis.a385;

import irvine.oeis.partition.SolidTableaux;

/**
 * A385413 Number of solid standard Young tableaux of 2n cells and height &gt;= n.
 * @author Gregory Morse
 */
public class A385413 extends SolidTableaux {

  /** Construct the sequence. */
  public A385413() {
    super(0, -2, Mode.AT_LEAST);
  }
}
