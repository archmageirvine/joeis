package irvine.oeis.a364;

import irvine.oeis.a046.A046315;
import irvine.oeis.a123.A123096;

/**
 * A364148 Prime numbers that are the exact average of six consecutive odd semiprimes.
 * @author Gregory Morse
 */
public class A364148 extends A123096 {

  /** Construct the sequence. */
  public A364148() {
    super(new A046315(), 6, PRIME);
  }
}
