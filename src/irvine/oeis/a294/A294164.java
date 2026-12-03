package irvine.oeis.a294;

import irvine.oeis.LambdaSequence;
import irvine.oeis.a291.A291844;

/**
 * A294164 Column 4 of triangle A291844.
 * @author Gregory Morse
 */
public class A294164 extends LambdaSequence {

  /** Construct the sequence. */
  public A294164() {
    super(7, A291844.column(4));
  }
}
