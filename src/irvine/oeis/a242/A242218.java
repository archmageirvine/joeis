package irvine.oeis.a242;

import irvine.oeis.a000.A000040;
import irvine.oeis.a123.A123096;

/**
 * A242218 Semiprimes which are the arithmetic mean of three consecutive primes.
 * @author Gregory Morse
 */
public class A242218 extends A123096 {

  /** Construct the sequence. */
  public A242218() {
    super(new A000040(), 3, SEMIPRIME);
  }
}
