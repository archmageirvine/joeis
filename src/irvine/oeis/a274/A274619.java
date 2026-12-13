package irvine.oeis.a274;

import irvine.oeis.LambdaSequence;
import irvine.oeis.a269.A269526;

/**
 * A274619 Fourth column of A274528.
 * @author Gregory Morse
 */
public class A274619 extends LambdaSequence {

  /** Construct the sequence. */
  public A274619() {
    this(new A269526());
  }

  private A274619(final A269526 table) {
    super(0, n -> table.matrixElement(n + 1, 4).subtract(1));
  }
}
