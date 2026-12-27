package irvine.oeis.a373;

import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A373286 a(n) = Product_{k=1..n} (k^2 mod n if k^2 mod n &gt; 0).
 * @author Gregory Morse
 */
public class A373286 extends LambdaSequence {

  /** Construct the sequence. */
  public A373286() {
    super(1, n ->
      Integers.SINGLETON.product(1, n, k -> Z.valueOf(k).square().mod(Z.valueOf(n)).max(Z.ONE)));
  }
}
