package irvine.oeis.a118;

import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.transform.MultiTransformSequence;

/**
 * A118189 Column 0 of the matrix log of triangle A118185, after term in row n is multiplied by n: a(n) = n*[log(A118185)](n,0), where A118185(n,k) = 4^(k*(n-k)).
 * @author Gregory Morse
 */
public class A118189 extends MultiTransformSequence {

  /** Construct the sequence. */
  public A118189() {
    super(0, (self, n) -> Z.valueOf(n).subtract(Integers.SINGLETON.sum(1, n - 1, k -> Z.FOUR.pow(k * (n - k)).multiply(self.a(k)))), "0");
  }
}
