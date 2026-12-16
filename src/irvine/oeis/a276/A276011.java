package irvine.oeis.a276;

import irvine.oeis.NestedSequence;
import irvine.oeis.a225.A225901;
import irvine.oeis.a273.A273662;
import irvine.oeis.a273.A273670;

/**
 * A276011 Permutation of nonnegative integers: a(n) = A273662(A225901(A273670(n))).
 * @author Gregory Morse
 */
public class A276011 extends NestedSequence {

  /** Construct the sequence. */
  public A276011() {
    super(0, new A273662(), new NestedSequence(0, new A225901(), new A273670()));
  }
}
