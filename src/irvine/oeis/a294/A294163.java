package irvine.oeis.a294;

import irvine.oeis.LambdaSequence;
import irvine.oeis.a291.A291844;

/**
 * A294163 Column 3 of triangle A291844.
 * @author Gregory Morse
 */
public class A294163 extends LambdaSequence {

  /** Construct the sequence. */
  public A294163() {
    super(5, A291844.column(3));
  }
}
