package irvine.oeis.a343;

import irvine.math.MemoryFunctionInt2;
import irvine.math.z.Z;
import irvine.oeis.transform.TernaryWord;
import irvine.oeis.triangle.AntidiagonalSequence;

/**
 * A343836 Array T(n, k), n, k &gt; 0, read by antidiagonals; the balanced ternary representation of T(n, k) is obtained by adding componentwise (i.e., without carries) the digits in the balanced ternary representations of n and of k.
 * @author Gregory Morse
 */
public class A343836 extends AntidiagonalSequence {

  /** Construct the sequence. */
  public A343836() {
    super(new MemoryFunctionInt2<Z>() {
      @Override
      protected Z compute(final int n, final int k) {
        return TernaryWord.component(n, k, 2);
      }
    });
  }
}
