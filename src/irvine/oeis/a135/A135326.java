package irvine.oeis.a135;

import irvine.oeis.a005.A005043;
import irvine.oeis.a130.A130450;

/**
 * A135326 Sum of all n-digit terms of A005043.
 * @author Gregory Morse
 */
public class A135326 extends A130450 {

  /** Construct the sequence. */
  public A135326() {
    super(new A005043());
  }
}
