package irvine.oeis.a334;

import irvine.oeis.CompositionStatisticFilter;

/**
 * A334966 Numbers k such that the k-th composition in standard order (row k of A066099) has weakly decreasing non- adjacent parts.
 * @author Gregory Morse
 */
public class A334966 extends CompositionStatisticFilter {

  /** Construct the sequence. */
  public A334966() {
    super(1, p -> ordered(p, 2, false));
  }
}
