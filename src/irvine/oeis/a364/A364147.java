package irvine.oeis.a364;

import irvine.oeis.a046.A046315;
import irvine.oeis.a123.A123096;

/**
 * A364147 Prime numbers that are the exact average of five consecutive odd semiprimes.
 * @author Gregory Morse
 */
public class A364147 extends A123096 {

  /** Construct the sequence. */
  public A364147() {
    super(new A046315(), 5, PRIME);
  }
}
