package irvine.oeis.a334;

import irvine.oeis.CompositionWordFilter;

/**
 * A334266 Numbers k such that the k-th composition in standard order is both a reversed Lyndon word and a co-Lyndon word.
 * @author Gregory Morse
 */
public class A334266 extends CompositionWordFilter {

  /** Construct the sequence. */
  public A334266() {
    super(1, p -> cyclicExtreme(p, true, false, true) && cyclicExtreme(p, false, true, true));
  }
}
