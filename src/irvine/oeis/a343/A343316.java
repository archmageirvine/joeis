package irvine.oeis.a343;

import irvine.math.MemoryFunctionInt2;
import irvine.math.z.Z;
import irvine.oeis.transform.TernaryWord;
import irvine.oeis.triangle.AntidiagonalSequence;

/**
 * A343316 Array T(n, k), n, k &gt; 0, read by antidiagonals; the balanced ternary representation of T(n, k) is obtained by multiplying componentwise the digits in the balanced ternary representations of n and of k.
 * @author Gregory Morse
 */
public class A343316 extends AntidiagonalSequence {

  /** Construct the sequence. */
  public A343316() {
    super(new MemoryFunctionInt2<Z>() {
      @Override
      protected Z compute(final int n, final int k) {
        return TernaryWord.component(n, k, 1);
      }
    });
  }
}
