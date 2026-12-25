package irvine.oeis.a304;

import irvine.math.z.Z;
import irvine.oeis.a134.A134958;
import irvine.oeis.transform.BinomialTransformSequence;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A304968 Number of labeled hypertrees spanning some subset of {1,...,n}, with singleton edges allowed.
 * @author Gregory Morse
 */
public class A304968 extends BinomialTransformSequence {

  /** Construct the sequence. */
  public A304968() {
    super(0, new SimpleTransformSequence(0, new A134958(), (n, v) -> n == 1 ? Z.ONE : v), 0);
  }
}
