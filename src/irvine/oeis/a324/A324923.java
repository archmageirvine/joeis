package irvine.oeis.a324;

import irvine.oeis.a317.A317713;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A324923 Number of distinct factors in the factorization of n into factors q(i) = prime(i)/i, i &gt; 0.
 * @author Gregory Morse
 */
public class A324923 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A324923() {
    super(1, new A317713(), k -> k.subtract(1));
  }
}
