package irvine.oeis.a319;

import irvine.oeis.a007.A007605;
import irvine.oeis.transform.PairTransformSequence;

/**
 * A319675 Sum of digits of prime(n) and digits of prime(n+1).
 * @author Gregory Morse
 */
public class A319675 extends PairTransformSequence {

  /** Construct the sequence. */
  public A319675() {
    super(1, new A007605(), new A007605().skip(1), (n, u, v) -> u.add(v));
  }
}
