package irvine.oeis.a349;

import irvine.oeis.transform.PairTransformSequence;

/**
 * A349615 a(n) = A349613(n) + A349614(n).
 * @author Gregory Morse
 */
public class A349615 extends PairTransformSequence {

  /** Construct the sequence. */
  public A349615() {
    super(1, new A349613(), new A349614(), (n, u, v) -> u.add(v));
  }
}
