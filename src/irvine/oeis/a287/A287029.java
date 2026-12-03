package irvine.oeis.a287;

import irvine.oeis.LambdaSequence;
import irvine.oeis.a286.A286800;

/**
 * A287029 Row sums of A286800.
 * @author Gregory Morse
 */
public class A287029 extends LambdaSequence {

  /** Construct the sequence. */
  public A287029() {
    super(1, A286800.rowSums());
  }
}
