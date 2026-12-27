package irvine.oeis.a363;

import irvine.oeis.a046.A046315;
import irvine.oeis.a123.A123096;

/**
 * A363074 Prime numbers that are the exact average of two consecutive odd semiprimes.
 * @author Gregory Morse
 */
public class A363074 extends A123096 {

  /** Construct the sequence. */
  public A363074() {
    super(new A046315(), 2, PRIME);
  }
}
