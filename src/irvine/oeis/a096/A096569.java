package irvine.oeis.a096;

import irvine.oeis.LambdaSequence;

/**
 * A096569 Number of compositions of n with first part 1 and no equal adjacent parts; this is column 1 of the array in A096568.
 * @author Gregory Morse
 */
public class A096569 extends LambdaSequence {

  /** Construct the sequence. */
  public A096569() {
    super(1, A096568.column(1));
  }
}
