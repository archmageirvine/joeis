package irvine.oeis.a105;

import irvine.oeis.transform.BinomialTransformTerms;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A105847 Inverse binomial transform of number triangle A105632.
 * @author Gregory Morse
 */
public class A105847 extends LambdaTriangle {

  /** Construct the sequence. */
  public A105847() {
    super(0, (n, k) -> BinomialTransformTerms.weighted(n, -1, j -> A105632.entry(j, k)));
  }
}
