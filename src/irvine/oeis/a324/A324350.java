package irvine.oeis.a324;

import irvine.math.MemoryFunctionInt2;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.AntidiagonalSequence;

/**
 * A324350 Square array read by antidiagonals: A(x,y) = gcd(A276086(x),A276086(y)), for x, y &gt;= 0.
 * @author Gregory Morse
 */
public class A324350 extends AntidiagonalSequence {

  /** Construct the sequence. */
  public A324350() {
    super(new MemoryFunctionInt2<Z>() {
      @Override
      protected Z compute(final int n, final int k) {
        return Functions.PRIMORIAL_BASE_EXP.z(n).gcd(Functions.PRIMORIAL_BASE_EXP.z(k));
      }
    });
  }
}
