package irvine.oeis.a294;

import irvine.oeis.LambdaSequence;
import irvine.oeis.a291.A291844;

/**
 * A294160 Column 0 of triangle A291844.
 * @author Gregory Morse
 */
public class A294160 extends LambdaSequence {

  /** Construct the sequence. */
  public A294160() {
    super(0, A291844.column(0));
  }
}
