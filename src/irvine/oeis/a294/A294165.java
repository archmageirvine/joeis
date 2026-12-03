package irvine.oeis.a294;

import irvine.oeis.LambdaSequence;
import irvine.oeis.a291.A291844;

/**
 * A294165 Column 5 of triangle A291844.
 * @author Gregory Morse
 */
public class A294165 extends LambdaSequence {

  /** Construct the sequence. */
  public A294165() {
    super(8, A291844.column(5));
  }
}
