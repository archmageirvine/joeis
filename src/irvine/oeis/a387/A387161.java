package irvine.oeis.a387;

import irvine.oeis.a000.A000027;
import irvine.oeis.a364.A364286;

/**
 * A387161 Numbers k for which A324644(k)/A324198(k) = 3.
 * @author Gregory Morse
 */
public class A387161 extends A364286 {

  /** Construct the sequence. */
  public A387161() {
    super(new A000027(), 3);
  }
}
