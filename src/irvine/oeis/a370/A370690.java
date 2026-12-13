package irvine.oeis.a370;

import irvine.oeis.LambdaSequence;

/**
 * A370690
 * @author Gregory Morse
 */
public class A370690 extends LambdaSequence {

  /** Construct the sequence. */
  public A370690() {
    super(1, n -> A370689.ratio(n).den());
  }
}
