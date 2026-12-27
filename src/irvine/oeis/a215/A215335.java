package irvine.oeis.a215;

import irvine.oeis.a208.A208772;
import irvine.oeis.transform.MobiusTransformSequence;

/**
 * A215335 Cyclically smooth Lyndon words with 3 colors.
 * @author Gregory Morse
 */
public class A215335 extends MobiusTransformSequence {

  /** Construct the sequence. */
  public A215335() {
    super(1, new A208772(), 0);
    super.next(); // Skip the term at 0.
  }
}
