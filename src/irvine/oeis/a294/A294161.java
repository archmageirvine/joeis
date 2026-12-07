package irvine.oeis.a294;

import irvine.oeis.LambdaSequence;
import irvine.oeis.a291.A291844;

/**
 * A294161 Column 1 of triangle A291844.
 * @author Gregory Morse
 */
public class A294161 extends LambdaSequence {

  /** Construct the sequence. */
  public A294161() {
    super(2, A291844.column(1));
  }
}
