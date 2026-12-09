package irvine.oeis.a348;

import java.util.Arrays;

import irvine.oeis.CompositionWordFilter;

/**
 * A348614 Numbers k such that the k-th composition in standard order has sum equal to twice its alternating sum.
 * @author Gregory Morse
 */
public class A348614 extends CompositionWordFilter {

  /** Construct the sequence. */
  public A348614() {
    super(1, p -> Arrays.stream(p).sum() == 2L * signedSum(p, 0b0101, false));
  }
}
