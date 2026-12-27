package irvine.oeis.a345;

import irvine.oeis.a000.A000040;
import irvine.oeis.a123.A123096;

/**
 * A345363 Composite numbers that are the exact average of three consecutive primes.
 * @author Gregory Morse
 */
public class A345363 extends A123096 {

  /** Construct the sequence. */
  public A345363() {
    super(new A000040(), 3, COMPOSITE);
  }
}
