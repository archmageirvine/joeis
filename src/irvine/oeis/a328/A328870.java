package irvine.oeis.a328;

import irvine.oeis.base.BinaryRunLengthFilter;

/**
 * A328870 Numbers whose lengths of runs of 1's in their reversed binary expansion are not weakly increasing.
 * @author Gregory Morse
 */
public class A328870 extends BinaryRunLengthFilter {

  /** Construct the sequence. */
  public A328870() {
    super(runs -> !A328869.weaklyDecreasing(runs));
  }
}
