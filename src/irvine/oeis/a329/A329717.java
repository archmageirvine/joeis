package irvine.oeis.a329;

import irvine.math.z.Z;
import irvine.oeis.a001.A001221;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A329717 a(n) is n (plus or minus) the number of distinct primes dividing n according to parity (even or odd).
 * @author Gregory Morse
 */
public class A329717 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A329717() {
    super(1, new A001221(), (n, v) -> v.multiply(Z.valueOf(-1).pow(v)).add(n));
  }
}
