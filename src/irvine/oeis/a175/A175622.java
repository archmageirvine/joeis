package irvine.oeis.a175;

import irvine.math.z.Z;
import irvine.oeis.a001.A001358;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A175622 a(n) = 2^(semiprime(n)-4) mod semiprime(n).
 * @author Gregory Morse
 */
public class A175622 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A175622() {
    super(1, new A001358(), k -> Z.TWO.modPow(k.subtract(4), k));
  }
}
