package irvine.oeis.a332;

import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaArray;

/**
 * A332502 Rectangular array read by antidiagonals: T(n,k) = floor(n + k*r), where r = golden ratio = (1+sqrt(5))/2.
 * @author Gregory Morse
 */
public class A332502 extends LambdaArray {

  /** Construct the sequence. */
  public A332502() {
    super(0, (n, k) -> Z.valueOf(k).square().multiply(5).sqrt().add(k).divide2().add(n));
  }
}
