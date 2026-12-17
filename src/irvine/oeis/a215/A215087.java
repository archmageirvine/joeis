package irvine.oeis.a215;

import irvine.oeis.partition.SolidTableaux;

/**
 * A215087 Number of solid standard Young tableaux of n cells and height &lt;= 2.
 * @author Gregory Morse
 */
public class A215087 extends SolidTableaux {

  /** Construct the sequence. */
  public A215087() {
    super(0, 2, Mode.AT_MOST);
  }
}
