package irvine.oeis.a357;

import java.util.Arrays;

import irvine.oeis.CompositionStatisticFilter;

/**
 * A357708 Numbers k such that the k-th composition in standard order has sum equal to twice its maximum part.
 * @author Gregory Morse
 */
public class A357708 extends CompositionStatisticFilter {

  /** Construct the sequence. */
  public A357708() {
    super(1, p -> p.length > 0 && Arrays.stream(p).sum() == 2L * Arrays.stream(p).max().getAsInt());
  }
}
