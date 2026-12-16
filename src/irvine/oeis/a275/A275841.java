package irvine.oeis.a275;

import irvine.oeis.NestedSequence;
import irvine.oeis.a273.A273663;
import irvine.oeis.a273.A273670;

/**
 * A275841 Permutation of nonnegative integers: a(n) = A273663(A275837(A273670(n))).
 * @author Gregory Morse
 */
public class A275841 extends NestedSequence {

  /** Construct the sequence. */
  public A275841() {
    super(0, new A273663(), new NestedSequence(0, new A275837(), new A273670()));
  }
}
