package irvine.oeis.a253;

import irvine.math.MemoryFunctionInt2;
import irvine.math.z.Z;
import irvine.oeis.transform.TernaryWord;
import irvine.oeis.triangle.AntidiagonalSequence;

/**
 * A253586 The sum of the i-th ternary digits of n, k, and A(n,k) equals 0 (mod 3) for each i&gt;=0 (leading zeros included); square array A(n,k), n&gt;=0, k&gt;=0, read by antidiagonals.
 * @author Gregory Morse
 */
public class A253586 extends AntidiagonalSequence {

  /** Construct the sequence. */
  public A253586() {
    super(new MemoryFunctionInt2<Z>() {
      @Override
      protected Z compute(final int n, final int k) {
        return TernaryWord.component(n, k, 0);
      }
    });
  }
}
