package irvine.oeis.a294;

import irvine.oeis.LambdaSequence;
import irvine.oeis.a291.A291843;

/**
 * A294167 Column 1 of triangle A291843.
 * @author Gregory Morse
 */
public class A294167 extends LambdaSequence {

  /** Construct the sequence. */
  public A294167() {
    super(3, A291843.column(1));
  }
}
