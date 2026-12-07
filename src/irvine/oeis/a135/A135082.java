package irvine.oeis.a135;

import irvine.oeis.LambdaSequence;

/**
 * A135082 Column 1 of triangle A135080.
 * @author Gregory Morse
 */
public class A135082 extends LambdaSequence {

  /** Construct the sequence. */
  public A135082() {
    super(0, new A135080().column(1, 0));
  }
}
