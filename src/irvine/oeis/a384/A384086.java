package irvine.oeis.a384;

import irvine.math.z.Z;
import irvine.oeis.transform.LinearProductDiagonal;

/**
 * A384086 a(n) = [x^n] Product_{k=1..n} ((1 + k*x)/(1 - k*x))^2.
 * @author Gregory Morse
 */
public class A384086 extends LinearProductDiagonal {

  /** Construct the sequence. */
  public A384086() {
    super(Z::valueOf, n -> 2, n -> 2);
  }
}
