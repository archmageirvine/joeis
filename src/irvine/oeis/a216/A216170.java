package irvine.oeis.a216;

import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001567;

/**
 * A216170 Fermat pseudoprimes to base 2 of the form (n^2 + 2*n)/3.
 * @author Georg Fischer
 */
public class A216170 extends FilterSequence {

  /** Construct the sequence. */
  public A216170() {
    super(1, new A001567(), k -> k.multiply(3).add(1).isSquare());
  }
}
