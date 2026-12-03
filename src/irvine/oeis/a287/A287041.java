package irvine.oeis.a287;

import irvine.oeis.LambdaSequence;
import irvine.oeis.a286.A286783;

/**
 * A287041 Column 1 of A286783.
 * @author Gregory Morse
 */
public class A287041 extends LambdaSequence {

  /** Construct the sequence. */
  public A287041() {
    super(2, A286783.column(1));
  }
}
