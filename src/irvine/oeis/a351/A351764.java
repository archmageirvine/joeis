package irvine.oeis.a351;

import irvine.math.z.Z;
import irvine.oeis.transform.LinearProductDiagonal;

/**
 * A351764 a(n) = [x^n] Product_{k=1..n} (1 + k*x)^n / (1 - k*x)^n.
 * @author Gregory Morse
 */
public class A351764 extends LinearProductDiagonal {

  /** Construct the sequence. */
  public A351764() {
    super(Z::valueOf, n -> n, n -> n);
  }
}
