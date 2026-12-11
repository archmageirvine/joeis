package irvine.oeis.a100;

import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001097;
import irvine.oeis.closure.MultiplicativeClosureSequence;

/**
 * A100819 Composite numbers whose prime factors are twin primes.
 * @author Gregory Morse
 */
public class A100819 extends FilterSequence {

  /** Construct the sequence. */
  public A100819() {
    super(1, new MultiplicativeClosureSequence(1, new A001097()), COMPOSITE);
  }
}
