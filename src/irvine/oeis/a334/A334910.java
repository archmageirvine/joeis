package irvine.oeis.a334;

import irvine.oeis.a001.A001511;
import irvine.oeis.transform.BorderedHankelTransform;

/**
 * A334910 Hankel transform of the ruler function A001511.
 * @author Gregory Morse
 */
public class A334910 extends BorderedHankelTransform {

  /** Construct the sequence. */
  public A334910() {
    super(0, new A001511(), true);
  }
}
