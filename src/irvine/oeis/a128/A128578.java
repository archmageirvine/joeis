package irvine.oeis.a128;

import irvine.oeis.LambdaSequence;

/**
 * A128578 Main diagonal of table A128570.
 * @author Gregory Morse
 */
public class A128578 extends LambdaSequence {

  /** Construct the sequence. */
  public A128578() {
    super(0, new A128570().diagonal(0, 0));
  }
}
