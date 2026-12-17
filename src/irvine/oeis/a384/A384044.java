package irvine.oeis.a384;

import irvine.math.z.Z;
import irvine.oeis.transform.LinearProductDiagonal;

/**
 * A384044 a(n) = [x^n] Product_{k=1..n} (1 + k^3*x) / (1 - k^3*x).
 * @author Gregory Morse
 */
public class A384044 extends LinearProductDiagonal {

  /** Construct the sequence. */
  public A384044() {
    super(k -> Z.valueOf(k).pow(3), n -> 1, n -> 1);
  }
}
