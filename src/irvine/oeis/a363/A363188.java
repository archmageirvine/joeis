package irvine.oeis.a363;

import irvine.oeis.a046.A046315;
import irvine.oeis.a123.A123096;

/**
 * A363188 Prime numbers that are the exact average of four consecutive odd semiprimes.
 * @author Gregory Morse
 */
public class A363188 extends A123096 {

  /** Construct the sequence. */
  public A363188() {
    super(new A046315(), 4, PRIME);
  }
}
