package irvine.oeis.a365;

import irvine.oeis.a046.A046315;
import irvine.oeis.a123.A123096;

/**
 * A365201 Even semiprimes that are the exact average of four consecutive odd semiprimes.
 * @author Gregory Morse
 */
public class A365201 extends A123096 {

  /** Construct the sequence. */
  public A365201() {
    super(new A046315(), 4, t -> t.isEven() && t.divide2().isProbablePrime());
  }
}
