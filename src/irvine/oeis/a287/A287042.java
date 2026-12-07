package irvine.oeis.a287;

import irvine.oeis.LambdaSequence;
import irvine.oeis.a286.A286783;

/**
 * A287042 Column 2 of A286783.
 * @author Gregory Morse
 */
public class A287042 extends LambdaSequence {

  /** Construct the sequence. */
  public A287042() {
    super(3, A286783.column(2));
  }
}
