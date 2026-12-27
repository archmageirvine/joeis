package irvine.oeis.a364;

import irvine.oeis.a046.A046315;
import irvine.oeis.a123.A123096;

/**
 * A364321 Prime numbers that are the exact average of nine consecutive odd semiprimes.
 * @author Gregory Morse
 */
public class A364321 extends A123096 {

  /** Construct the sequence. */
  public A364321() {
    super(new A046315(), 9, PRIME);
  }
}
