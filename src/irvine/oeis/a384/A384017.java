package irvine.oeis.a384;

import irvine.math.z.Z;
import irvine.oeis.transform.LinearProductDiagonal;

/**
 * A384017 a(n) = [x^n] Product_{k=0..n} (1 + k*x)^5.
 * @author Gregory Morse
 */
public class A384017 extends LinearProductDiagonal {

  /** Construct the sequence. */
  public A384017() {
    super(Z::valueOf, n -> 5, n -> 0);
  }
}
