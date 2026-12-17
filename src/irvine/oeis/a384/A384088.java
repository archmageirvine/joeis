package irvine.oeis.a384;

import irvine.math.z.Z;
import irvine.oeis.transform.LinearProductDiagonal;

/**
 * A384088 a(n) = [x^n] Product_{k=1..n} ((1 + k*x)/(1 - k*x))^4.
 * @author Gregory Morse
 */
public class A384088 extends LinearProductDiagonal {

  /** Construct the sequence. */
  public A384088() {
    super(Z::valueOf, n -> 4, n -> 4);
  }
}
