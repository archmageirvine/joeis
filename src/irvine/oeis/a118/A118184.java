package irvine.oeis.a118;

import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.transform.MultiTransformSequence;

/**
 * A118184 Column 0 of the matrix log of triangle A118180, after term in row n is multiplied by n: a(n) = n*[log(A118180)](n,0), where A118180(n,k) = 3^(k*(n-k)).
 * @author Gregory Morse
 */
public class A118184 extends MultiTransformSequence {

  /** Construct the sequence. */
  public A118184() {
    super(0, (self, n) -> Z.valueOf(n).subtract(Integers.SINGLETON.sum(1, n - 1, k -> Z.THREE.pow(k * (n - k)).multiply(self.a(k)))), "0");
  }
}
