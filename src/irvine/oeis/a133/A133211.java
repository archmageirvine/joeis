package irvine.oeis.a133;

import irvine.oeis.a001.A001608;
import irvine.oeis.a130.A130450;

/**
 * A133211 Sum of all n-digit Perrin numbers.
 * @author Gregory Morse
 */
public class A133211 extends A130450 {

  /** Construct the sequence. */
  public A133211() {
    super(new A001608());
  }
}
