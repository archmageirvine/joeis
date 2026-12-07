package irvine.oeis.a287;

import irvine.oeis.LambdaSequence;
import irvine.oeis.a286.A286783;

/**
 * A287043 Column 3 of A286783.
 * @author Gregory Morse
 */
public class A287043 extends LambdaSequence {

  /** Construct the sequence. */
  public A287043() {
    super(4, A286783.column(3));
  }
}
