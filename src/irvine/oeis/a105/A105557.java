package irvine.oeis.a105;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A105557 Row sums of triangle A105556, in which column n equals the row sums of A001263^n, which is the n-th matrix power of the Narayana triangle A001263.
 * @author Gregory Morse
 */
public class A105557 extends RowSumSequence {

  /** Construct the sequence. */
  public A105557() {
    super(0, new A105556());
  }
}
