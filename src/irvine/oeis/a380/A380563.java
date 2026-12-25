package irvine.oeis.a380;

import irvine.oeis.a010.A010060;
import irvine.oeis.base.InverseRunLengthArray;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A380563 Rectangular array R  read by descending antidiagonals: (row 1) = (R(1,k)) = (1 + A010060(k)), k &gt;= 1; (row n+1) = inverse runlength sequence of row n; and R(n,1) = (1, 1, 1, 1, 1,...) = (A130196(n)) for n &gt;= 1. See Comments.
 * @author Gregory Morse
 */
public class A380563 extends InverseRunLengthArray {

  /** Construct the sequence. */
  public A380563() {
    super(new SimpleTransformSequence(new A010060(), v -> v.add(1)), 1);
  }
}
