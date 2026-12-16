package irvine.oeis.a275;

import irvine.oeis.NestedSequence;
import irvine.oeis.a225.A225901;
import irvine.oeis.a273.A273670;

/**
 * A275954 a(n) = A225901(A273670(A225901(n))).
 * @author Gregory Morse
 */
public class A275954 extends NestedSequence {

  /** Construct the sequence. */
  public A275954() {
    super(0, new A225901(), new NestedSequence(0, new A273670(), new A225901()));
  }
}
