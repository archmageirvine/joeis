package irvine.oeis.a371;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;
import irvine.oeis.base.BinaryIndexTransforms;

/**
 * A371293 Numbers whose binary indices have (1) prime indices covering an initial interval and (2) squarefree product.
 * @author Gregory Morse
 */
public class A371293 extends FilterSequence {

  /** Construct the sequence. */
  public A371293() {
    super(1, new A000027(), n -> BinaryIndexTransforms.squarefreeProduct(n) && BinaryIndexTransforms.primePrefix(n));
  }
}
