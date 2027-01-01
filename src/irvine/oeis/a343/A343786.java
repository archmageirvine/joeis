package irvine.oeis.a343;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.cons.RapidRationalSum;

/**
 * A343786 Decimal expansion of Sum_{k&gt;=0} 2^(3^k)/(2^(2*(3^k)) + 2^(3^k) + 1).
 * @author Gregory Morse
 */
public class A343786 extends RapidRationalSum {

  /** Construct the sequence. */
  public A343786() {
    super(0, 0, 1,
      k -> new Q(Z.ONE.shiftLeft(Z.THREE.pow(k).intValueExact()),
        Z.ONE.shiftLeft(2 * Z.THREE.pow(k).intValueExact()).add(Z.ONE.shiftLeft(Z.THREE.pow(k).intValueExact())).add(1)));
  }
}
