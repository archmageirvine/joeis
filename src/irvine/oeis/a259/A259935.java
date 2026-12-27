package irvine.oeis.a259;

import irvine.oeis.DifferenceSequence;

/**
 * A259935 Infinite sequence of positive integers such that a(n) = A000005(a(1) + a(2) + ... + a(n)) for all n &gt;= 1.
 * @author Gregory Morse
 */
public class A259935 extends DifferenceSequence {

  /** Construct the sequence. */
  public A259935() {
    super(1, new A259934());
  }
}
