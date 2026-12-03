package irvine.oeis.a125;

import irvine.oeis.LambdaSequence;

/**
 * A125787 Main diagonal of table A125781.
 * @author Gregory Morse
 */
public class A125787 extends LambdaSequence {

  /** Construct the sequence. */
  public A125787() {
    super(0, new A125781().diagonal(0, 0));
  }
}
