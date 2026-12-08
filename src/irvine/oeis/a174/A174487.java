package irvine.oeis.a174;

import irvine.oeis.LambdaSequence;

/**
 * A174487 Column 1 of triangle A174485.
 * @author Gregory Morse
 */
public class A174487 extends LambdaSequence {

  /** Construct the sequence. */
  public A174487() {
    super(0, new A174485().column(1, 0));
  }
}
