package irvine.oeis.a352;

import irvine.oeis.a000.A000108;
import irvine.oeis.a111.A111594;

/**
 * A352366 Triangle read by rows. The incomplete Bell transform of the Catalan numbers.
 * @author Gregory Morse
 */
public class A352366 extends A111594 {

  /** Construct the sequence. */
  public A352366() {
    super(0, new A000108());
  }
}
