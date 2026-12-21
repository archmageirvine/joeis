package irvine.oeis.a143;

import irvine.oeis.a005.A005408;
import irvine.oeis.triangle.Eigentriangle;

/**
 * A143865 Eigentriangle of A099375 (odd number subsequences decrescendo).
 * @author Gregory Morse
 */
public class A143865 extends Eigentriangle {

  /** Construct the sequence. */
  public A143865() {
    super(1, new A005408(), Input.COLUMN);
  }
}
