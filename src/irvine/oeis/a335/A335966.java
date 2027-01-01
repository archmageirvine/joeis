package irvine.oeis.a335;

import irvine.math.z.Z;
import irvine.oeis.a056.A056939;
import irvine.oeis.transform.SimpleTransformSequence;
import irvine.oeis.triangle.RowSumSequence;

/**
 * A335966 a(n) is the number of odd terms in the n-th row of triangle A056939.
 * @author Gregory Morse
 */
public class A335966 extends RowSumSequence {

  /** Construct the sequence. */
  public A335966() {
    super(0, new SimpleTransformSequence(0, new A056939(), k -> k.isOdd() ? Z.ONE : Z.ZERO));
  }
}
