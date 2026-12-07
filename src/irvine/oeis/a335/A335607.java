package irvine.oeis.a335;

import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaArray;

/**
 * A335607 Rectangular array by antidiagonals: T(n,k) = floor(n + k*r), where r = sqrt(2).
 * @author Gregory Morse
 */
public class A335607 extends LambdaArray {

  /** Construct the sequence. */
  public A335607() {
    super(0, (n, k) -> Z.valueOf(k).square().multiply2().sqrt().add(n));
  }
}
