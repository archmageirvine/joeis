package irvine.oeis.a276;

import irvine.oeis.NestedSequence;
import irvine.oeis.a225.A225901;
import irvine.oeis.a256.A256450;
import irvine.oeis.a273.A273663;

/**
 * A276012 Permutation of nonnegative integers: a(n) = A273663(A225901(A256450(n))).
 * @author Gregory Morse
 */
public class A276012 extends NestedSequence {

  /** Construct the sequence. */
  public A276012() {
    super(0, new A273663(), new NestedSequence(0, new A225901(), new A256450()));
  }
}
