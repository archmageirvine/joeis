package irvine.oeis.a125;

import irvine.oeis.LambdaSequence;

/**
 * A125782 Column 2 of table A125781.
 * @author Gregory Morse
 */
public class A125782 extends LambdaSequence {

  /** Construct the sequence. */
  public A125782() {
    super(0, new A125781().column(2));
  }
}
