package irvine.oeis.a316;

import irvine.oeis.LambdaSequence;

/**
 * A316677 Number of paths from {0}^n to {n}^n that always move closer to {n}^n.
 * @author Gregory Morse
 */
public class A316677 extends LambdaSequence {

  private static final A316674 ARRAY = new A316674();

  /** Construct the sequence. */
  public A316677() {
    super(0, n -> ARRAY.a(n, n));
  }
}
