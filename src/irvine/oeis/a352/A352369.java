package irvine.oeis.a352;

import irvine.oeis.a000.A000984;
import irvine.oeis.a111.A111594;

/**
 * A352369 Triangle read by rows. The incomplete Bell transform of the central binomial numbers.
 * @author Gregory Morse
 */
public class A352369 extends A111594 {

  /** Construct the sequence. */
  public A352369() {
    super(0, new A000984());
  }
}
