package irvine.oeis.a384;

import irvine.math.z.Z;
import irvine.oeis.transform.LinearProductDiagonal;

/**
 * A384089 a(n) = [x^n] Product_{k=0..n-1} (1 + k*x)^n.
 * @author Gregory Morse
 */
public class A384089 extends LinearProductDiagonal {

  /** Construct the sequence. */
  public A384089() {
    super(k -> Z.valueOf(k - 1), n -> n, n -> 0);
  }
}
