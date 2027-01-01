package irvine.oeis.a131;

import irvine.oeis.a002.A002736;
import irvine.oeis.a130.A130450;

/**
 * A131972 Sum of all n-digit Apery numbers.
 * @author Gregory Morse
 */
public class A131972 extends A130450 {

  /** Construct the sequence. */
  public A131972() {
    super(new A002736());
  }
}
