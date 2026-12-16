package irvine.oeis.a275;

import irvine.oeis.NestedSequence;
import irvine.oeis.a225.A225901;
import irvine.oeis.a256.A256450;

/**
 * A275952 a(n) = A225901(A256450(A225901(n))).
 * @author Gregory Morse
 */
public class A275952 extends NestedSequence {

  /** Construct the sequence. */
  public A275952() {
    super(0, new A225901(), new NestedSequence(0, new A256450(), new A225901()));
  }
}
