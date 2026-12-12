package irvine.oeis.a379;

import irvine.oeis.LambdaSequence;

/**
 * A379129
 * @author Gregory Morse
 */
public class A379129 extends LambdaSequence {

  /** Construct the sequence. */
  public A379129() {
    super(1, n -> A379113.count(n, true));
  }
}
