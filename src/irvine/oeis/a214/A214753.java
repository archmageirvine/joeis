package irvine.oeis.a214;

import irvine.oeis.partition.SolidTableaux;

/**
 * A214753 Number T(n,k) of solid standard Young tableaux of n cells and height = k; triangle T(n,k), n&gt;=0, 0&lt;=k&lt;=n, read by rows.
 * @author Gregory Morse
 */
public class A214753 extends SolidTableaux {

  /** Construct the sequence. */
  public A214753() {
    super(0, -1, Mode.EXACT);
  }
}
