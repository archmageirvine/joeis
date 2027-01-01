package irvine.oeis.a105;

import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001591;

/**
 * A105757 Prime Fibonacci 5-step numbers, A001591.
 * @author Gregory Morse
 */
public class A105757 extends FilterSequence {

  /** Construct the sequence. */
  public A105757() {
    super(1, new A001591(), PRIME);
  }
}
