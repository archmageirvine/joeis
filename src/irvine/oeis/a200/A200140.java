package irvine.oeis.a200;

import irvine.oeis.LambdaSequence;

/**
 * A200140 Central terms in odd-indexed rows of triangle A200171.
 * @author Gregory Morse
 */
public class A200140 extends LambdaSequence {

  /** Construct the sequence. */
  public A200140() {
    super(1, n -> A200171.entry(2 * n - 1, n));
  }
}
