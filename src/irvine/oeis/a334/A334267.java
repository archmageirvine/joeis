package irvine.oeis.a334;

import irvine.oeis.CompositionWordFilter;

/**
 * A334267 Numbers k such that the k-th composition in standard order is both a Lyndon word and a reversed co-Lyndon word.
 * @author Gregory Morse
 */
public class A334267 extends CompositionWordFilter {

  /** Construct the sequence. */
  public A334267() {
    super(1, p -> cyclicExtreme(p, false, false, true) && cyclicExtreme(p, true, true, true));
  }
}
