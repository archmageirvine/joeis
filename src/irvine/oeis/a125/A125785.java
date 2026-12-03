package irvine.oeis.a125;

import irvine.oeis.LambdaSequence;

/**
 * A125785 Column 5 of table A125781.
 * @author Gregory Morse
 */
public class A125785 extends LambdaSequence {

  /** Construct the sequence. */
  public A125785() {
    super(0, new A125781().column(5));
  }
}
