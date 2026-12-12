package irvine.oeis.a349;

import irvine.oeis.transform.PairTransformSequence;

/**
 * A349439 a(n) = A349437(n) + A349438(n).
 * @author Gregory Morse
 */
public class A349439 extends PairTransformSequence {

  /** Construct the sequence. */
  public A349439() {
    super(1, new A349437(), new A349438(), (n, u, v) -> u.add(v));
  }
}
