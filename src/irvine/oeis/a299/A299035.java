package irvine.oeis.a299;

import irvine.math.z.Z;
import irvine.oeis.transform.LinearProductDiagonal;

/**
 * A299035 a(n) = [x^n] Product_{k=1..n} 1/(1-k^k*x).
 * @author Gregory Morse
 */
public class A299035 extends LinearProductDiagonal {

  /** Construct the sequence. */
  public A299035() {
    super(k -> Z.valueOf(k).pow(k), n -> 0, n -> 1);
  }
}
