package irvine.oeis.a334;

import irvine.oeis.FilterSequence;
import irvine.oeis.a049.A049445;

/**
 * A334344 Binary Moran numbers: numbers k such that k divided by its binary weight (A000120) is a prime number.
 * @author Gregory Morse
 */
public class A334344 extends FilterSequence {

  /** Construct the sequence. */
  public A334344() {
    super(1, new A049445(), k -> k.divide(k.bitCount()).isProbablePrime());
  }
}
