package irvine.oeis.a201;

import irvine.oeis.a007.A007061;
import irvine.oeis.transform.RunLengthTransform;

/**
 * A201881 Run lengths in maximally unpredictable sequences A007061, A038219.
 * @author Gregory Morse
 */
public class A201881 extends RunLengthTransform {

  /** Construct the sequence. */
  public A201881() {
    super(1, new A007061());
  }
}
