package irvine.oeis.a335;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A335343 Number of k-colored graphs on n nodes with restricted labels.
 * @author Gregory Morse
 */
public class A335343 extends RowSumSequence {

  /** Construct the sequence. */
  public A335343() {
    super(0, new A335330());
  }
}
