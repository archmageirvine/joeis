package irvine.oeis.a375;

import irvine.oeis.CompositionWordFilter;

/**
 * A375407 Numbers k such that the k-th composition in standard order (row k of A066099) matches both of the dashed patterns 23-1 and 1-32.
 * @author Gregory Morse
 */
public class A375407 extends CompositionWordFilter {

  /** Construct the sequence. */
  public A375407() {
    super(1, p -> dashedPattern(p, false) && dashedPattern(p, true));
  }
}
