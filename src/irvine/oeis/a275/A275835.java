package irvine.oeis.a275;

import irvine.oeis.NestedSequence;
import irvine.oeis.a225.A225901;
import irvine.oeis.a273.A273667;

/**
 * A275835 Permutation of nonnegative integers: a(n) = A273667(A225901(n)).
 * @author Gregory Morse
 */
public class A275835 extends NestedSequence {

  /** Construct the sequence. */
  public A275835() {
    super(0, new A273667(), new A225901());
  }
}
