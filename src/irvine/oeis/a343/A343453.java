package irvine.oeis.a343;

import irvine.math.z.Z;
import irvine.oeis.PartialSumSequence;
import irvine.oeis.a342.A342101;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A343453 The number of 3's minus the number of 2's among the first n terms of A342101.
 * @author Gregory Morse
 */
public class A343453 extends PartialSumSequence {

  /** Construct the sequence. */
  public A343453() {
    super(1, new SimpleTransformSequence(1, new A342101(),
            v -> v.equals(Z.THREE) ? Z.ONE : Z.TWO.equals(v) ? Z.NEG_ONE : Z.ZERO));
  }
}
