package irvine.oeis.a364;

import irvine.oeis.a046.A046315;
import irvine.oeis.a123.A123096;

/**
 * A364149 Prime numbers that are the exact average of seven consecutive odd semiprimes.
 * @author Gregory Morse
 */
public class A364149 extends A123096 {

  /** Construct the sequence. */
  public A364149() {
    super(new A046315(), 7, PRIME);
  }
}
