package irvine.oeis.a274;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A274651 Triangle read by rows: T(n,k), (1&lt;=k&lt;=n), in which each term is the least positive integer such that no row, column, diagonal, or antidiagonal contains a repeated term.
 * @author Gregory Morse
 */
public class A274651 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A274651() {
    super(1, new A274650(), v -> v.add(1));
  }
}
