package irvine.oeis.a274;

import irvine.oeis.LambdaSequence;
import irvine.oeis.a269.A269526;

/**
 * A274615 Third column (that is, the c=2 column) of array in A274528.
 * @author Gregory Morse
 */
public class A274615 extends LambdaSequence {

  /** Construct the sequence. */
  public A274615() {
    this(new A269526());
  }

  private A274615(final A269526 table) {
    super(0, n -> table.matrixElement(n + 1, 3).subtract(1));
  }
}
