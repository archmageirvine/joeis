package irvine.oeis.a131;

import irvine.oeis.a002.A002064;
import irvine.oeis.a130.A130450;

/**
 * A131700 Sum of all n-digit Cullen numbers.
 * @author Gregory Morse
 */
public class A131700 extends A130450 {

  /** Construct the sequence. */
  public A131700() {
    super(new A002064());
  }
}
