package irvine.oeis.a358;

import irvine.oeis.a050.A050289;
import irvine.oeis.a199.A199631;

/**
 * A358705 Zeroless pandigital numbers whose square has each digit 1 to 9 twice.
 * @author Georg Fischer, Gregory Morse
 */
public class A358705 extends A199631 {

  /** Construct the sequence. */
  public A358705() {
    super(new A050289(), 9, 2);
  }
}
