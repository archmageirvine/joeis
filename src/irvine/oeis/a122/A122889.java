package irvine.oeis.a122;

import irvine.oeis.LambdaSequence;
import irvine.oeis.a135.A135080;

/**
 * A122889 Antidiagonal sums of table A122888.
 * @author Gregory Morse
 */
public class A122889 extends LambdaSequence {

  /** Construct the sequence. */
  public A122889() {
    super(0, new A135080()::iterationAntidiagonalSum);
  }
}
