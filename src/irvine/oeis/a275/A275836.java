package irvine.oeis.a275;

import irvine.oeis.NestedSequence;
import irvine.oeis.a225.A225901;
import irvine.oeis.a273.A273668;

/**
 * A275836 Permutation of nonnegative integers: a(n) = A225901(A273668(n)).
 * @author Gregory Morse
 */
public class A275836 extends NestedSequence {

  /** Construct the sequence. */
  public A275836() {
    super(0, new A225901(), new A273668());
  }
}
