package irvine.oeis.a384;

import irvine.math.z.Z;
import irvine.oeis.transform.LinearProductDiagonal;

/**
 * A384087 a(n) = [x^n] Product_{k=1..n} ((1 + k*x)/(1 - k*x))^3.
 * @author Gregory Morse
 */
public class A384087 extends LinearProductDiagonal {

  /** Construct the sequence. */
  public A384087() {
    super(Z::valueOf, n -> 3, n -> 3);
  }
}
