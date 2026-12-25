package irvine.oeis.a289;

import irvine.oeis.a120.A120572;
import irvine.oeis.transform.AffineSubsequence;

/**
 * A289155 Smallest area of triangle with integer sides and area = n times perimeter.
 * @author Gregory Morse
 */
public class A289155 extends AffineSubsequence {

  /** Construct the sequence. */
  public A289155() {
    super(1, new A120572(), 2, 0);
  }
}
