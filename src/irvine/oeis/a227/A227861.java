package irvine.oeis.a227;

import irvine.oeis.a191.A191475;
import irvine.oeis.a191.A191476;
import irvine.oeis.transform.PairTransformSequence;

/**
 * A227861 Sum i + j for integers 2^i*3^j (A033845).
 * @author Gregory Morse
 */
public class A227861 extends PairTransformSequence {

  /** Construct the sequence. */
  public A227861() {
    super(1, new A191475(), new A191476(), (n, u, v) -> u.add(v));
  }
}
