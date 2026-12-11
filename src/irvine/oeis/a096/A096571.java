package irvine.oeis.a096;

import irvine.oeis.LambdaSequence;

/**
 * A096571 Number of compositions of n with first part 3 and no equal adjacent parts; this is column 3 of the array in A096568.
 * @author Gregory Morse
 */
public class A096571 extends LambdaSequence {

  /** Construct the sequence. */
  public A096571() {
    super(1, A096568.column(3));
  }
}
