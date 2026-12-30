package irvine.oeis.a094;

import irvine.math.z.Z;
import irvine.oeis.recur.MexSequence;

/**
 * A094511 Smallest number distinct from n, not occurring earlier and having in binary representation not more ones than n.
 * @author Gregory Morse
 */
public class A094511 extends MexSequence {

  /** Construct the sequence. */
  public A094511() {
    super(1, (s, n) -> s.mex(k -> !k.equals(Z.valueOf(n)) && k.bitCount() <= Long.bitCount(n)), "");
  }
}
