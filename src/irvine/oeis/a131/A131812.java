package irvine.oeis.a131;

import irvine.oeis.a003.A003261;
import irvine.oeis.a130.A130450;

/**
 * A131812 Sum of all n-digit Woodall numbers.
 * @author Gregory Morse
 */
public class A131812 extends A130450 {

  /** Construct the sequence. */
  public A131812() {
    super(new A003261());
  }
}
