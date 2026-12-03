package irvine.oeis.a294;

import irvine.oeis.LambdaSequence;
import irvine.oeis.a291.A291844;

/**
 * A294162 Column 2 of triangle A291844.
 * @author Gregory Morse
 */
public class A294162 extends LambdaSequence {

  /** Construct the sequence. */
  public A294162() {
    super(4, A291844.column(2));
  }
}
