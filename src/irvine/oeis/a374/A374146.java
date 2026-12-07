package irvine.oeis.a374;

import irvine.oeis.DirectSequence;
import irvine.oeis.a001.A001223;
import irvine.oeis.a004.A004648;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A374146 a(n) = prime(g) mod g where prime gap g = prime(n+1) - prime(n).
 * @author Gregory Morse
 */
public class A374146 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A374146() {
    super(1, DirectSequence.create(new A004648()), new A001223());
  }
}
