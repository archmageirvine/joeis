package irvine.oeis.a305;

import irvine.oeis.LambdaSequence;

/**
 * A305463 Inverse permutation to A305458.
 * @author Gregory Morse
 */
public class A305463 extends LambdaSequence {

  /** Construct the sequence. */
  public A305463() {
    super(0, n -> A305458.transform(n, true));
  }
}
