package irvine.oeis.a125;

import irvine.oeis.LambdaSequence;

/**
 * A125786 Column 6 of table A125781.
 * @author Gregory Morse
 */
public class A125786 extends LambdaSequence {

  /** Construct the sequence. */
  public A125786() {
    super(0, new A125781().column(6));
  }
}
