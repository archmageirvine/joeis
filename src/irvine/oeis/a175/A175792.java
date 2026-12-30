package irvine.oeis.a175;

import irvine.math.z.Z;
import irvine.oeis.PartialSumSequence;
import irvine.oeis.a000.A000796;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A175792 a(n) = Sum_{k=1..n} (-1)^A000796(k), excess of the number of even over odd digits in the first n digits of Pi.
 * @author Gregory Morse
 */
public class A175792 extends PartialSumSequence {

  /** Construct the sequence. */
  public A175792() {
    super(1, new SimpleTransformSequence(new A000796(), d -> d.isEven() ? Z.ONE : Z.NEG_ONE));
  }
}
