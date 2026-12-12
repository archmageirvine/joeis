package irvine.oeis.a349;

import irvine.oeis.a011.A011782;
import irvine.oeis.transform.PairTransformSequence;

/**
 * A349053 Number of non-weakly alternating integer compositions of n.
 * @author Gregory Morse
 */
public class A349053 extends PairTransformSequence {

  /** Construct the sequence. */
  public A349053() {
    super(0, new A011782(), new A349052(), (n, u, v) -> u.subtract(v));
  }
}
