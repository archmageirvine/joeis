package irvine.oeis.a125;

import irvine.oeis.LambdaSequence;

/**
 * A125784 Column 4 of table A125781.
 * @author Gregory Morse
 */
public class A125784 extends LambdaSequence {

  /** Construct the sequence. */
  public A125784() {
    super(0, new A125781().column(4));
  }
}
