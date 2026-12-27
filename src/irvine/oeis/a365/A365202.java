package irvine.oeis.a365;

import irvine.oeis.a046.A046315;
import irvine.oeis.a123.A123096;

/**
 * A365202 Even semiprimes that are the exact average of six consecutive odd semiprimes.
 * @author Gregory Morse
 */
public class A365202 extends A123096 {

  /** Construct the sequence. */
  public A365202() {
    super(new A046315(), 6, t -> t.isEven() && t.divide2().isProbablePrime());
  }
}
