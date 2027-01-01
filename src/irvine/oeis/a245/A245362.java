package irvine.oeis.a245;

import irvine.oeis.a000.A000290;
import irvine.oeis.a108.A108849;

/**
 * A245362 Semiprimes whose reversal + 1 is a square.
 * @author Gregory Morse
 */
public class A245362 extends A108849 {

  /** Construct the sequence. */
  public A245362() {
    super(new A000290(), 1);
  }
}
