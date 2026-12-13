package irvine.oeis.a385;

import irvine.oeis.DistinctSequence;

/**
 * A385818 The number k such that the k-th composition in standard order lists the maximal run lengths of each nonnegative integer's binary indices, with duplicates removed.
 * @author Gregory Morse
 */
public class A385818 extends DistinctSequence {

  /** Construct the sequence. */
  public A385818() {
    super(new A385889());
  }
}
