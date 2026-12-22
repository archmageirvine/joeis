package irvine.oeis.a132;

import irvine.math.q.Q;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A132327 a(n) = Product{k&gt;=0} (1 + floor(n/3^k)).
 * @author Gregory Morse
 */
public class A132327 extends LambdaSequence {

  /** Construct the sequence. */
  public A132327() {
    super(0, n -> Integers.SINGLETON.product(0, n, k -> new Q(n, Z.THREE.pow(k)).floor().add(1)));
  }
}
