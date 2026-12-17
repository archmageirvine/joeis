package irvine.oeis.a299;

import irvine.math.function.Functions;
import irvine.oeis.transform.LinearProductDiagonal;

/**
 * A299036 a(n) = [x^n] Product_{k=1..n} 1/(1-k!*x).
 * @author Gregory Morse
 */
public class A299036 extends LinearProductDiagonal {

  /** Construct the sequence. */
  public A299036() {
    super(Functions.FACTORIAL::z, n -> 0, n -> 1);
  }
}
