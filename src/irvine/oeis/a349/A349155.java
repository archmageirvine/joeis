package irvine.oeis.a349;

import java.util.Arrays;

import irvine.oeis.CompositionWordFilter;

/**
 * A349155 Numbers k such that the k-th composition in standard order has sum equal to negative twice its reverse- alternating sum.
 * @author Gregory Morse
 */
public class A349155 extends CompositionWordFilter {

  /** Construct the sequence. */
  public A349155() {
    super(1, p -> Arrays.stream(p).sum() == -2L * signedSum(p, 0b0101, true));
  }
}
