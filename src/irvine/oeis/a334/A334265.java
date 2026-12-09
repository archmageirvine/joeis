package irvine.oeis.a334;

import irvine.oeis.CompositionWordFilter;

/**
 * A334265 Numbers k such that the k-th composition in standard order is a reversed Lyndon word.
 * @author Gregory Morse
 */
public class A334265 extends CompositionWordFilter {

  /** Construct the sequence. */
  public A334265() {
    super(1, p -> cyclicExtreme(p, true, false, true));
  }
}
