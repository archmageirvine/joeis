package irvine.oeis.a258;

import irvine.oeis.a054.A054429;
import irvine.oeis.a165.A165199;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A258746 Permutation of the positive integers: this permutation transforms the enumeration system of positive irreducible fractions A007305/A047679 (Stern-Brocot) into the enumeration system A162909/A162910 (Bird), and vice versa.
 * @author Gregory Morse
 */
public class A258746 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A258746() {
    super(1, new A054429(), new A165199());
  }
}
