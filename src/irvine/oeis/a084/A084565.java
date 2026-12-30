package irvine.oeis.a084;

import irvine.oeis.a007.A007127;
import irvine.oeis.transform.InverseEulerTransform;

/**
 * A084565 Number of connected switching classes of signed graphs with n nodes.
 * @author Gregory Morse
 */
public class A084565 extends InverseEulerTransform {

  /** Construct the sequence. */
  public A084565() {
    super(1, new A007127());
  }
}
