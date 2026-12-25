package irvine.oeis.a378;

import irvine.oeis.a010.A010060;
import irvine.oeis.base.InverseRunLengthArray;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A378396 Rectangular array read by descending antidiagonals: (row 1) = u, and for n &gt;= 2, (row  n) = u-inverse runlength sequence of u, where u = 1 + A010060. See Comments.
 * @author Gregory Morse
 */
public class A378396 extends InverseRunLengthArray {

  /** Construct the sequence. */
  public A378396() {
    super(new SimpleTransformSequence(new A010060(), v -> v.add(1)));
  }
}
