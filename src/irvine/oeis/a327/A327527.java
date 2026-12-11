package irvine.oeis.a327;

import irvine.oeis.a034.A034444;
import irvine.oeis.a368.A368251;
import irvine.oeis.transform.PairTransformSequence;

/**
 * A327527 Number of uniform divisors of n.
 * @author Gregory Morse
 */
public class A327527 extends PairTransformSequence {

  /** Construct the sequence. */
  public A327527() {
    super(1, new A034444(), new A368251(), (n, u, v) -> u.add(v));
  }
}
