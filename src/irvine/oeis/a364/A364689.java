package irvine.oeis.a364;

import irvine.oeis.a046.A046315;
import irvine.oeis.a123.A123096;

/**
 * A364689 Prime numbers that are the exact average of ten consecutive odd semiprimes.
 * @author Gregory Morse
 */
public class A364689 extends A123096 {

  /** Construct the sequence. */
  public A364689() {
    super(new A046315(), 10, PRIME);
  }
}
