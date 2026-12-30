package irvine.oeis.a175;

import irvine.math.z.Z;
import irvine.oeis.PartialSumSequence;
import irvine.oeis.a001.A001622;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A175816 a(n) = Sum_{k=1..n} (-1)^A001622(k).
 * @author Gregory Morse
 */
public class A175816 extends PartialSumSequence {

  /** Construct the sequence. */
  public A175816() {
    super(1, new SimpleTransformSequence(new A001622(), d -> d.isEven() ? Z.ONE : Z.NEG_ONE));
  }
}
