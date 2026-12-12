package irvine.oeis.a265;

import irvine.math.z.Z;
import irvine.oeis.a145.A145649;
import irvine.oeis.a260.A260438;
import irvine.oeis.transform.PairTransformSequence;

/**
 * A265859 Unluckiness of n.
 * @author Gregory Morse
 */
public class A265859 extends PairTransformSequence {

  /** Construct the sequence. */
  public A265859() {
    super(1, new A145649(), new A260438(), (n, u, v) -> Z.ONE.subtract(u).multiply(v));
  }
}
