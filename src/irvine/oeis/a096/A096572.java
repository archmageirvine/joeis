package irvine.oeis.a096;

import irvine.oeis.LambdaSequence;

/**
 * A096572 Number of compositions of n with first part 4 and no equal adjacent parts; this is column 4 of the array in A096568.
 * @author Gregory Morse
 */
public class A096572 extends LambdaSequence {

  /** Construct the sequence. */
  public A096572() {
    super(1, A096568.column(4));
  }
}
