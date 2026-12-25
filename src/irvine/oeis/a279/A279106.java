package irvine.oeis.a279;

import irvine.oeis.a174.A174973;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A279106 a(n) = number of legs in each part of the symmetric representation of sigma(A279105(n)).
 * @author Gregory Morse
 */
public class A279106 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A279106() {
    super(1, new A174973(), k -> k.multiply2().subtract(1));
  }
}
