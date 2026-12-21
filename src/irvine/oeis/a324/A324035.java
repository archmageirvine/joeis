package irvine.oeis.a324;

import irvine.math.z.Z;
import irvine.oeis.a088.A088975;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A324035 Irregular triangle read by rows of the entries of the Collatz tree A088975 modulo 6, starting with entry 8 == 2 (mod 6).
 * @author Gregory Morse
 */
public class A324035 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A324035() {
    super(0, new A088975().skip(3), n -> Z.valueOf(n.mod(6)));
  }
}
