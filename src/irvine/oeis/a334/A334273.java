package irvine.oeis.a334;

import irvine.oeis.CompositionWordFilter;

/**
 * A334273 Numbers k such that the k-th composition in standard order is both a reversed necklace and a co-necklace.
 * @author Gregory Morse
 */
public class A334273 extends CompositionWordFilter {

  /** Construct the sequence. */
  public A334273() {
    super(1, p -> cyclicExtreme(p, true, false, false) && cyclicExtreme(p, false, true, false));
  }
}
