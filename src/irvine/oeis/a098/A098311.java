package irvine.oeis.a098;

import irvine.math.z.Z;
import irvine.oeis.recur.MexSequence;

/**
 * A098311 Smallest number not occurring earlier and coprime to a(ceiling(n/2)); a(1)=1.
 * @author Gregory Morse
 */
public class A098311 extends MexSequence {

  /** Construct the sequence. */
  public A098311() {
    super(1, (s, n) -> s.mex(k -> k.gcd(s.a((n + 1) / 2)).equals(Z.ONE)), "1");
  }
}
