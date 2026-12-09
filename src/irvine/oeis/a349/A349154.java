package irvine.oeis.a349;

import java.util.Arrays;

import irvine.oeis.CompositionWordFilter;

/**
 * A349154 Numbers k such that the k-th composition in standard order has sum equal to negative twice its alternating sum.
 * @author Gregory Morse
 */
public class A349154 extends CompositionWordFilter {

  /** Construct the sequence. */
  public A349154() {
    super(1, p -> Arrays.stream(p).sum() == -2L * signedSum(p, 0b0101, false));
  }
}
