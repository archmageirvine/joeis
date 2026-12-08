package irvine.oeis.a309;

import irvine.oeis.a181.A181391;

/**
 * A309363 Van Eck's sequence (cf. A181391), but outputting 2 for a new number, not 0.
 * @author Gregory Morse
 */
public class A309363 extends A181391 {

  /** Construct the sequence. */
  public A309363() {
    super(0, 2);
  }
}
