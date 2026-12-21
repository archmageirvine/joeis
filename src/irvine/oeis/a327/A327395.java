package irvine.oeis.a327;

import irvine.oeis.Combiner;
import irvine.oeis.a000.A000027;

/**
 * A327395 Quotient of n over the maximum connected divisor of n.
 * @author Gregory Morse
 */
public class A327395 extends Combiner {

  /** Construct the sequence. */
  public A327395() {
    super(1, new A000027(), new A327076(), DIVIDE);
  }
}
