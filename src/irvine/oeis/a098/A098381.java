package irvine.oeis.a098;

import irvine.math.z.Z;
import irvine.oeis.a097.A097883;
import irvine.oeis.transform.SimpleTransformSequence;
import irvine.oeis.triangle.RowSumSequence;

/**
 * A098381 Difference between the number of odd entries and the number of even entries of the n-th row of the triangle A097883.
 * @author Gregory Morse
 */
public class A098381 extends RowSumSequence {

  /** Construct the sequence. */
  public A098381() {
    super(1, new SimpleTransformSequence(0, new A097883(), v -> v.isOdd() ? Z.ONE : Z.NEG_ONE));
  }
}
