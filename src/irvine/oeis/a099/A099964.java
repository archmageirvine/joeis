package irvine.oeis.a099;

import irvine.math.predicate.Predicates;

/**
 * A099964 Triangle read by rows: The n-th row is constructed by forming the partial sums of the previous row, reading from the right and if n is a triangular number repeating the final term.
 * @author Gregory Morse
 */
public class A099964 extends A099961 {

  protected A099964(final int column) {
    super(column == 1 ? 1 : 0, n -> Predicates.TRIANGULAR.is(n), column);
  }

  /** Construct the sequence. */
  public A099964() {
    this(-1);
  }
}
