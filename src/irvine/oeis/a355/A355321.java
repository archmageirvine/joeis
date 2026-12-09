package irvine.oeis.a355;

import java.util.Arrays;

import irvine.oeis.CompositionStatisticFilter;

/**
 * A355321 Numbers k such that the k-th composition in standard order has the same number of even parts as odd.
 * @author Gregory Morse
 */
public class A355321 extends CompositionStatisticFilter {

  /** Construct the sequence. */
  public A355321() {
    super(1, p -> Arrays.stream(p).map(v -> v & 1).sum() * 2L == p.length);
  }
}
