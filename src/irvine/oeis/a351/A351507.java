package irvine.oeis.a351;

import irvine.math.z.Z;
import irvine.oeis.transform.LinearProductDiagonal;

/**
 * A351507 a(n) = [x^n] Product_{k=1..n} (1 + k*x)^n.
 * @author Gregory Morse
 */
public class A351507 extends LinearProductDiagonal {

  /** Construct the sequence. */
  public A351507() {
    super(Z::valueOf, n -> n, n -> 0);
  }
}
