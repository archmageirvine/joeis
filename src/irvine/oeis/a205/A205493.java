package irvine.oeis.a205;

import irvine.oeis.LambdaSequence;

/**
 * A205493 Third row or column of table A205497.
 * @author Gregory Morse
 */
public class A205493 extends LambdaSequence {

  /** Construct the sequence. */
  public A205493() {
    super(0, n -> new A205497().a(n + 5, 3));
  }
}
