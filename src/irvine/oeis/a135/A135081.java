package irvine.oeis.a135;

import irvine.oeis.LambdaSequence;
import irvine.oeis.a187.A187005;

/**
 * A135081 Column 0 of triangle A135080.
 * @author Gregory Morse
 */
public class A135081 extends LambdaSequence {

  /** Construct the sequence. */
  public A135081() {
    super(0, new A187005()::diagonal);
  }
}
