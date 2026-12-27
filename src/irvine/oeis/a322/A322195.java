package irvine.oeis.a322;

import irvine.oeis.gf.HyperbolicPairCoefficients;

/**
 * A322195 a(n) = [x^n*y^n/n!^2] (cosh(x)*cosh(y) + sinh(x) + sinh(y)) / (1 - sinh(x)*sinh(y)), for n &gt;= 0.
 * @author Gregory Morse
 */
public class A322195 extends HyperbolicPairCoefficients {

  /** Construct the sequence. */
  public A322195() {
    super(0, Mode.DIAGONAL);
  }
}
