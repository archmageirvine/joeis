package irvine.oeis.a118;

import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.transform.MultiTransformSequence;

/**
 * A118197 Column 0 of the matrix log of triangle A117401, after term in row n is multiplied by n: a(n) = n*[log(A117401)](n,0), where A117401(n,k) = 2^(k*(n-k)).
 * @author Gregory Morse
 */
public class A118197 extends MultiTransformSequence {

  /** Construct the sequence. */
  public A118197() {
    super(0, (self, n) -> Z.valueOf(n).subtract(Integers.SINGLETON.sum(1, n - 1, k -> Z.TWO.pow(k * (n - k)).multiply(self.a(k)))), "0");
  }
}
