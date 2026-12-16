package irvine.oeis.a275;

import irvine.oeis.NestedSequence;
import irvine.oeis.a225.A225901;
import irvine.oeis.a273.A273667;

/**
 * A275837 Permutation of nonnegative integers: a(n) = A225901(A273667(n)).
 * @author Gregory Morse
 */
public class A275837 extends NestedSequence {

  /** Construct the sequence. */
  public A275837() {
    super(0, new A225901(), new A273667());
  }
}
