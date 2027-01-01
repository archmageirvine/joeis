package irvine.oeis.a340;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.cons.RapidRationalSum;

/**
 * A340841 Decimal expansion of Sum_{n&gt;=0} 1/(n*2^n + 1).
 * @author Gregory Morse
 */
public class A340841 extends RapidRationalSum {

  /** Construct the sequence. */
  public A340841() {
    super(1, 0, 1,
      k -> new Q(1, Z.valueOf(k).shiftLeft(k).add(1)));
  }
}
