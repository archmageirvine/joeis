package irvine.oeis.a384;

import irvine.math.z.Z;
import irvine.oeis.transform.LinearProductDiagonal;

/**
 * A384060 a(n) = [x^n] Product_{k=0..n} 1/(1 - k*x)^4.
 * @author Gregory Morse
 */
public class A384060 extends LinearProductDiagonal {

  /** Construct the sequence. */
  public A384060() {
    super(Z::valueOf, n -> 0, n -> 4);
  }
}
