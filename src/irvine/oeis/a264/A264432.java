package irvine.oeis.a264;

import irvine.oeis.a000.A000110;
import irvine.oeis.transform.EgfExponentialTransform;

/**
 * A264432 Third-order Bell numbers.
 * @author Gregory Morse
 */
public class A264432 extends EgfExponentialTransform {

  /** Construct the sequence. */
  public A264432() {
    super(new EgfExponentialTransform(new A000110()));
  }
}
