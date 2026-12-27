package irvine.oeis.a156;

import irvine.oeis.DistinctFactorProducts;
import irvine.oeis.a000.A000312;

/**
 * A156223 Numbers that are products of distinct terms in A000312.
 * @author Gregory Morse
 */
public class A156223 extends DistinctFactorProducts {

  /** Construct the sequence. */
  public A156223() {
    super(new A000312(), true);
  }
}
