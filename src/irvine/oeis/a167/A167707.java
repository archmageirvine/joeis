package irvine.oeis.a167;

import irvine.oeis.UnionSequence;
import irvine.oeis.a001.A001097;
import irvine.oeis.a164.A164276;

/**
 * A167707 The non-single or nonisolated numbers. The union of non-single (or nonisolated or twin) primes and non-single (or nonisolated) nonprimes.
 * @author Gregory Morse
 */
public class A167707 extends UnionSequence {

  /** Construct the sequence. */
  public A167707() {
    super(new A001097(), new A164276());
  }
}
