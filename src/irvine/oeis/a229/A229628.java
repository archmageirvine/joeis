package irvine.oeis.a229;

import irvine.oeis.a000.A000265;
import irvine.oeis.transform.BorderedHankelTransform;

/**
 * A229628 Hankel transform of A000265 (odd part of n).
 * @author Gregory Morse
 */
public class A229628 extends BorderedHankelTransform {

  /** Construct the sequence. */
  public A229628() {
    super(1, new A000265(), false);
  }
}
