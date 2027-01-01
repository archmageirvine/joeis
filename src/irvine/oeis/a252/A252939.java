package irvine.oeis.a252;

import irvine.oeis.DifferenceSequence;

/**
 * A252939 First differences of A252912.
 * @author Gregory Morse
 */
public class A252939 extends DifferenceSequence {

  /** Construct the sequence. */
  public A252939() {
    super(1, new A252912());
  }
}
