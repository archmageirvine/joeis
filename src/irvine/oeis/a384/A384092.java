package irvine.oeis.a384;

import irvine.math.z.Z;
import irvine.oeis.transform.LinearProductDiagonal;

/**
 * A384092 a(n) = [x^n] Product_{k=1..n} 1/(1 - k^2*x)^n.
 * @author Gregory Morse
 */
public class A384092 extends LinearProductDiagonal {

  /** Construct the sequence. */
  public A384092() {
    super(k -> Z.valueOf(k).square(), n -> 0, n -> n);
  }
}
