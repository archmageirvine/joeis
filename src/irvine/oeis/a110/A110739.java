package irvine.oeis.a110;

import irvine.oeis.LambdaSequence;

/**
 * A110739 Arithmetic mean of row n in A112668.
 * @author Gregory Morse
 */
public class A110739 extends LambdaSequence {

  /** Construct the sequence. */
  public A110739() {
    super(1, n -> new A110737().a(n).divide(n));
  }
}
