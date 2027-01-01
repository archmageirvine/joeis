package irvine.oeis.a133;

import irvine.oeis.a000.A000110;
import irvine.oeis.a130.A130450;

/**
 * A133120 Sum of all n-digit Bell numbers.
 * @author Gregory Morse
 */
public class A133120 extends A130450 {

  /** Construct the sequence. */
  public A133120() {
    super(new A000110());
  }
}
