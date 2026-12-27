package irvine.oeis.a322;

import irvine.oeis.gf.HyperbolicPairCoefficients;

/**
 * A322196 a(n) = [x^(n+1)*y^n/((n+1)!*n!)] (cosh(x)*cosh(y) + sinh(x) + sinh(y)) / (1 - sinh(x)*sinh(y)), for n &gt;= 0.
 * @author Gregory Morse
 */
public class A322196 extends HyperbolicPairCoefficients {

  /** Construct the sequence. */
  public A322196() {
    super(0, Mode.ADJACENT);
  }
}
