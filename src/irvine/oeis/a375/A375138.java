package irvine.oeis.a375;

import irvine.oeis.CompositionWordFilter;

/**
 * A375138 Numbers k such that the k-th composition in standard order (row k of A066099) matches the dashed pattern 23-1.
 * @author Gregory Morse
 */
public class A375138 extends CompositionWordFilter {

  /** Construct the sequence. */
  public A375138() {
    super(1, p -> dashedPattern(p, true));
  }
}
