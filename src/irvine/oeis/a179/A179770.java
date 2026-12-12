package irvine.oeis.a179;

import irvine.math.z.Z;
import irvine.oeis.a122.A122242;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A179770 The fourth central column of triangle A122242, i.e., A179761(4), A179761(11), A179761(20), A179761(31), ...
 * @author Gregory Morse
 */
public class A179770 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A179770() {
    super(new A122242(), k -> k.testBit(k.bitLength() / 2 - 1) ? Z.ONE : Z.ZERO);
  }
}
