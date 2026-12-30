package irvine.oeis.a304;

import irvine.oeis.InverseSequence;

/**
 * A304754 Permutation of natural numbers: a(1) = 1; a(n) = 1+A064413(A064664(n)-1).
 * @author Gregory Morse
 */
public class A304754 extends InverseSequence {

  /** Construct the sequence. */
  public A304754() {
    super(1, new A304753());
  }
}
