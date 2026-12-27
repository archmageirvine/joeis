package irvine.oeis.a363;

import irvine.oeis.a046.A046315;
import irvine.oeis.a123.A123096;

/**
 * A363187 Prime numbers that are the average of three consecutive odd semiprimes.
 * @author Gregory Morse
 */
public class A363187 extends A123096 {

  /** Construct the sequence. */
  public A363187() {
    super(new A046315(), 3, PRIME);
  }
}
