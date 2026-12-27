package irvine.oeis.a187;

import irvine.oeis.a001.A001359;
import irvine.oeis.recur.SparseAdditiveCounts;
import irvine.oeis.recur.SparseSupports;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A187785 Number of ways to write n=x+y (x,y&gt;=0) with {6x-1,6x+1} a twin prime pair and y a triangular number.
 * @author Gregory Morse
 */
public class A187785 extends SparseAdditiveCounts {

  /** Construct the sequence. */
  public A187785() {
    super(1, false, SparseSupports.of(new SimpleTransformSequence(new A001359().skip(1), p -> p.add(1).divide(6))), k -> k * (k + 1L) / 2);
  }
}
