package irvine.oeis.a351;

import irvine.math.z.Z;
import irvine.oeis.transform.LinearProductDiagonal;

/**
 * A351508 a(n) = [x^n] Product_{k=1..n} 1/(1 - k*x)^n.
 * @author Gregory Morse
 */
public class A351508 extends LinearProductDiagonal {

  /** Construct the sequence. */
  public A351508() {
    super(Z::valueOf, n -> 0, n -> n);
  }
}
