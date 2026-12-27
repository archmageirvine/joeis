package irvine.oeis.a365;

import irvine.oeis.a046.A046315;
import irvine.oeis.a123.A123096;

/**
 * A365200 Even semiprimes that are the exact average of two consecutive odd semiprimes.
 * @author Gregory Morse
 */
public class A365200 extends A123096 {

  /** Construct the sequence. */
  public A365200() {
    super(new A046315(), 2, t -> t.isEven() && t.divide2().isProbablePrime());
  }
}
