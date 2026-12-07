package irvine.oeis.a124;

import irvine.oeis.LambdaSequence;

/**
 * A124567 Main diagonal of table A124560.
 * @author Gregory Morse
 */
public class A124567 extends LambdaSequence {

  /** Construct the sequence. */
  public A124567() {
    super(0, new A124560().diagonal(0, 0));
  }
}
