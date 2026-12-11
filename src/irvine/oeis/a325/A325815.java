package irvine.oeis.a325;

import irvine.oeis.a034.A034444;
import irvine.oeis.a324.A324213;
import irvine.oeis.transform.PairTransformSequence;

/**
 * A325815 a(n) = A324213(n) - A034444(n).
 * @author Gregory Morse
 */
public class A325815 extends PairTransformSequence {

  /** Construct the sequence. */
  public A325815() {
    super(1, new A324213(), new A034444(), (n, u, v) -> u.subtract(v));
  }
}
