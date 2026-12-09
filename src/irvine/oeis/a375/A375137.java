package irvine.oeis.a375;

import irvine.oeis.CompositionWordFilter;

/**
 * A375137 Numbers k such that the k-th composition in standard order (row k of A066099) matches the dashed pattern 1-32.
 * @author Gregory Morse
 */
public class A375137 extends CompositionWordFilter {

  /** Construct the sequence. */
  public A375137() {
    super(1, p -> dashedPattern(p, false));
  }
}
