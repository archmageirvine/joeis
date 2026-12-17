package irvine.oeis.a384;

import irvine.math.z.Z;
import irvine.oeis.transform.LinearProductDiagonal;

/**
 * A384043 a(n) = [x^n] Product_{k=1..n} (1 + k^2*x) / (1 - k^2*x).
 * @author Gregory Morse
 */
public class A384043 extends LinearProductDiagonal {

  /** Construct the sequence. */
  public A384043() {
    super(k -> Z.valueOf(k).square(), n -> 1, n -> 1);
  }
}
