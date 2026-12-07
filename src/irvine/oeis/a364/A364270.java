package irvine.oeis.a364;

import irvine.oeis.a014.A014221;
import irvine.oeis.a014.A014222;
import irvine.oeis.transform.PairTransformSequence;

/**
 * A364270 a(n) = 2^^n + 3^^n, where ^^ indicates tetration.
 * @author Gregory Morse
 */
public class A364270 extends PairTransformSequence {

  /** Construct the sequence. */
  public A364270() {
    super(0, new A014221().skip(1), new A014222().skip(1), (n, u, v) -> u.add(v));
  }
}
