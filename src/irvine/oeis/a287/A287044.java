package irvine.oeis.a287;

import irvine.oeis.LambdaSequence;
import irvine.oeis.a286.A286783;

/**
 * A287044 Column 4 of A286783.
 * @author Gregory Morse
 */
public class A287044 extends LambdaSequence {

  /** Construct the sequence. */
  public A287044() {
    super(5, A286783.column(4));
  }
}
