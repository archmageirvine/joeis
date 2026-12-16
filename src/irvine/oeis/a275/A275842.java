package irvine.oeis.a275;

import irvine.oeis.NestedSequence;
import irvine.oeis.a273.A273663;
import irvine.oeis.a273.A273670;

/**
 * A275842 Permutation of nonnegative integers: a(n) = A273663(A275838(A273670(n))).
 * @author Gregory Morse
 */
public class A275842 extends NestedSequence {

  /** Construct the sequence. */
  public A275842() {
    super(0, new A273663(), new NestedSequence(0, new A275838(), new A273670()));
  }
}
