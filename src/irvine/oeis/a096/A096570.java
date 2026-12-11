package irvine.oeis.a096;

import irvine.oeis.LambdaSequence;

/**
 * A096570 Number of compositions of n with first part 2 and no equal adjacent parts; this is column 2 of the array in A096568.
 * @author Gregory Morse
 */
public class A096570 extends LambdaSequence {

  /** Construct the sequence. */
  public A096570() {
    super(1, A096568.column(2));
  }
}
