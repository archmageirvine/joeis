package irvine.oeis.a364;

import irvine.oeis.a046.A046315;
import irvine.oeis.a123.A123096;

/**
 * A364320 Prime numbers that are the exact average of eight consecutive odd semiprimes.
 * @author Gregory Morse
 */
public class A364320 extends A123096 {

  /** Construct the sequence. */
  public A364320() {
    super(new A046315(), 8, PRIME);
  }
}
