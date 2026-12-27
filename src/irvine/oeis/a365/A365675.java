package irvine.oeis.a365;

import irvine.oeis.triangle.RowPartialSumTriangle;
import irvine.oeis.triangle.RowSumSequence;

/**
 * A365675 a(n) = Sum_{k=0..n} p(k) where the p(k) are the partial sums of row n of A365676.
 * @author Gregory Morse
 */
public class A365675 extends RowSumSequence {

  /** Construct the sequence. */
  public A365675() {
    super(0, new RowPartialSumTriangle(new A365676()));
  }
}
