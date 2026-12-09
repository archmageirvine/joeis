package irvine.oeis.a334;

import irvine.oeis.CompositionWordFilter;

/**
 * A334274 Numbers k such that the k-th composition in standard order is both a necklace and a reversed co-necklace.
 * @author Gregory Morse
 */
public class A334274 extends CompositionWordFilter {

  /** Construct the sequence. */
  public A334274() {
    super(1, p -> cyclicExtreme(p, false, false, false) && cyclicExtreme(p, true, true, false));
  }
}
