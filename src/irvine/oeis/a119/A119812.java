package irvine.oeis.a119;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.cons.RapidRationalSum;

/**
 * A119812 Decimal expansion of the constant defined by binary sums involving Beatty sequences: c = Sum_{n&gt;=1} A049472(n)/2^n = Sum_{n&gt;=1} 1/2^A001951(n).
 * @author Gregory Morse
 */
public class A119812 extends RapidRationalSum {

  /** Construct the sequence. */
  public A119812() {
    super(0, 1, 1, k -> new Q(Z.ONE, Z.ONE.shiftLeft(Z.valueOf(k).square().multiply2().sqrt().intValueExact())));
  }
}
